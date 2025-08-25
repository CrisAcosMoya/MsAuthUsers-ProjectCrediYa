package co.com.model.users.gateways;

import co.com.model.users.Users;
import reactor.core.publisher.Mono;

public interface UsersRepository {

    Mono<Users> save(Users users);
    Mono<Boolean> existsByEmail(String email);
}
