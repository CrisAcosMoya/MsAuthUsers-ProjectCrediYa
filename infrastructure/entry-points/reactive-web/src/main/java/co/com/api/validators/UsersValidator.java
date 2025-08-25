package co.com.api.validators;

import co.com.api.dto.CodeError;
import co.com.api.dto.UsersRequest;
import co.com.constants.Constants;
import co.com.model.users.Users;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

@Slf4j
@Component
public class UsersValidator {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(Constants.Regex.EMAIL);

    public Mono<ValidationResult<Users>> validateAndMap(UsersRequest req) {
        log.trace("UsersValidator.validateAndMap - inicio");
        return Mono.just(req)
                .map(request -> {
                    // Validaciones: notar el uso de ValidationResult.<Users>invalid(...) en cada rama
                    if (isNullOrEmpty(request.getName())) {
                        return ValidationResult.<Users>invalid(
                                new CodeError(Constants.ErrorCodes.VALIDATION, Constants.Messages.NAME_REQUIRED));
                    }
                    if (isNullOrEmpty(request.getLastName())) {
                        return ValidationResult.<Users>invalid(
                                new CodeError(Constants.ErrorCodes.VALIDATION, Constants.Messages.LASTNAME_REQUIRED));
                    }
                    if (isNullOrEmpty(request.getEmail())) {
                        return ValidationResult.<Users>invalid(
                                new CodeError(Constants.ErrorCodes.VALIDATION, Constants.Messages.EMAIL_REQUIRED));
                    }
                    if (request.getSalaryBase() == null) {
                        return ValidationResult.<Users>invalid(
                                new CodeError(Constants.ErrorCodes.VALIDATION, Constants.Messages.SALARY_REQUIRED));
                    }
                    if (request.getSalaryBase() < 0 || request.getSalaryBase() > 15_000_000L) {
                        return ValidationResult.<Users>invalid(
                                new CodeError(Constants.ErrorCodes.VALIDATION, Constants.Messages.SALARY_RANGE));
                    }
                    if (!EMAIL_PATTERN.matcher(request.getEmail()).matches()) {
                        return ValidationResult.<Users>invalid(
                                new CodeError(Constants.ErrorCodes.VALIDATION, Constants.Messages.EMAIL_INVALID));
                    }

                    LocalDate birthDate = null;
                    if (request.getBirthDate() != null && !request.getBirthDate().isEmpty()) {
                        try {
                            birthDate = LocalDate.parse(request.getBirthDate());
                        } catch (DateTimeParseException ex) {
                            return ValidationResult.<Users>invalid(
                                    new CodeError(Constants.ErrorCodes.VALIDATION, Constants.Messages.INVALID_BIRTHDATE_FORMAT));
                        }
                    }

                    Users domain = Users.builder()
                            .name(request.getName().trim())
                            .lastName(request.getLastName().trim())
                            .birthDate(birthDate)
                            .address(request.getAddress())
                            .phoneNumber(request.getPhoneNumber())
                            .email(request.getEmail().trim().toLowerCase())
                            .salaryBase(request.getSalaryBase())
                            .build();

                    return ValidationResult.<Users>valid(domain);
                })
                // ahora el Mono es Mono<ValidationResult<Users>> y podemos tipar el lambda sin problemas
                .doOnSuccess((ValidationResult<Users> vr) -> {
                    if (vr.isValid()) {
                        Users user = vr.getData();
                        log.debug("UsersValidator: request validado para email={}", user.getEmail());
                    } else {
                        Object err = vr.getError();
                        String msg = (err instanceof CodeError) ? ((CodeError) err).getMessage() : String.valueOf(err);
                        log.warn("UsersValidator - validación fallida: {}", msg);
                    }
                });
    }

    private boolean isNullOrEmpty(String s) {
        return s == null || s.trim().isEmpty();
    }
}
