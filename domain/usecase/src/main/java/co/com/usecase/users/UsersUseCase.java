package co.com.usecase.users;

import co.com.model.users.Users;
import co.com.model.users.UsersRes;
import co.com.model.users.gateways.UsersRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class UsersUseCase {

    private final UsersRepository usersRepository;

    /**
     * Asume que 'users' ya fue validado por la capa de entrada.
     */
    public Mono<UsersRes> register(Users users) {
        return usersRepository.save(users)
                .map(saved -> new UsersRes(
                        saved.getId(),
                        saved.getName(),
                        saved.getLastName(),
                        saved.getEmail(),
                        saved.getSalaryBase()
                ));
    }
}
