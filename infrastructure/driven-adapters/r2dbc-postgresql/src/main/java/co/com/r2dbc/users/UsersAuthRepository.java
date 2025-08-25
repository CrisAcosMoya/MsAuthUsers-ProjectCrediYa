package co.com.r2dbc.users;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface UsersAuthRepository extends ReactiveCrudRepository<UsersEntity, Integer> {

    Mono<UsersEntity> findByEmail(String email);
}
