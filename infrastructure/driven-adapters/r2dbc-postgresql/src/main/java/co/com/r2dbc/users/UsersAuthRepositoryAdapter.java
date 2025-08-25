package co.com.r2dbc.users;

import co.com.model.users.Users;
import co.com.model.users.gateways.UsersRepository;
import co.com.r2dbc.mapper.UsersMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Slf4j
@Component
@RequiredArgsConstructor
public class UsersAuthRepositoryAdapter implements UsersRepository {

    private final UsersNativeRepository usersNativeRepository;
    private final UsersAuthRepository usersAuthRepository; // opcional, para exists check

    @Override
    public Mono<Users> save(Users users) {
        log.trace("Adapter.save - inicio: {}", users.getEmail());

        UsersEntity dto = UsersMapper.toDTO(users);

        return usersNativeRepository.saveUserIfNotExists(dto)
                .map(UsersMapper::toDomain)
                .doOnSuccess(u -> {
                    if (u != null && u.getEmail() != null) {
                        log.debug("Adapter.save - success: {}", u.getEmail());
                    } else {
                        log.debug("Adapter.save - success (usuario sin email)");
                    }
                })
                .doOnError(e -> log.warn("Adapter.save - error: {}", e.getMessage(), e));
    }

    @Override
    public Mono<Boolean> existsByEmail(String email) {
        log.trace("Adapter.existsByEmail - {}", email);
        return usersAuthRepository.findByEmail(email).hasElement();
    }
}