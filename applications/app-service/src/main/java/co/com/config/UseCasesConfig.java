package co.com.config;

import co.com.model.users.gateways.UsersRepository;
import co.com.usecase.users.UsersUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(basePackages = "co.com.usecase",
        includeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "^.+UseCase$")
        },
        useDefaultFilters = false)
public class UseCasesConfig {

    @Bean
    public UsersUseCase usersUseCase(UsersRepository usersRepository) {
        return new UsersUseCase(usersRepository);
    }
}
