package co.com.api;

import co.com.api.dto.CodeError;
import co.com.api.dto.UsersRequest;
import co.com.api.validators.UsersValidator;
import co.com.constants.Constants;
import co.com.r2dbc.exceptions.DuplicateEmailException;
import co.com.usecase.users.UsersUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class Handler {

    private final UsersUseCase usersUseCase;
    private final UsersValidator usersValidator;

    public Mono<ServerResponse> authUsers(ServerRequest serverRequest) {
        log.trace("Entrando a handler.authUsers");
        return serverRequest.bodyToMono(UsersRequest.class)
                .doOnSubscribe(s -> log.info("Request POST /api/v1/usuarios - iniciada"))
                .doOnNext(req -> log.debug("Request recibida: {}", req))
                // Validar y mapear a ValidationResult<Users>
                .flatMap(usersValidator::validateAndMap)
                // Si inválido -> 400 con ApiError, sino -> continuar
                .flatMap(validationResult -> {
                    if (!validationResult.isValid()) {
                        CodeError apiError = (CodeError) validationResult.getError();
                        return ServerResponse.badRequest()
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(apiError);
                    }
                    // válido -> llamar al usecase (que devuelve UsersResponse)
                    return usersUseCase.register(validationResult.getData())
                            .flatMap(res -> ServerResponse.created(serverRequest.uri())
                                    .contentType(MediaType.APPLICATION_JSON)
                                    .bodyValue(res));
                })
                // Manejo de errores de infraestructura: por ejemplo duplicado
                .onErrorResume(ex -> {
                    log.error("authUsers - error: {}", ex.getMessage());
                    if (ex instanceof DuplicateEmailException) {
                        CodeError apiError = new CodeError(Constants.ErrorCodes.DUPLICATE_EMAIL, ex.getMessage());
                        return ServerResponse.status(409)
                                .contentType(MediaType.APPLICATION_JSON)
                                .bodyValue(apiError);
                    }
                    CodeError internal = new CodeError(Constants.ErrorCodes.INTERNAL, Constants.Messages.INTERNAL_ERROR);
                    return ServerResponse.status(500)
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(internal);
                });
    }
}
