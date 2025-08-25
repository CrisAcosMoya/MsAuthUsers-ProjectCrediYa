package co.com.r2dbc.users;

import co.com.constants.Constants;
import co.com.r2dbc.exceptions.DuplicateEmailException;
import io.r2dbc.spi.Row;
import io.r2dbc.spi.RowMetadata;
import lombok.RequiredArgsConstructor;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@Repository
@RequiredArgsConstructor
public class UsersNativeRepository {

    private final DatabaseClient databaseClient;

    @Transactional
    public Mono<UsersEntity> saveUserIfNotExists(UsersEntity dto) {
        final String selectSql = "SELECT id, name, last_name, birth_date, address, phone_number, email, salary_base " +
                "FROM users WHERE email = :email";

        final String insertSql = "INSERT INTO users (name, last_name, birth_date, address, phone_number, email, salary_base) " +
                "VALUES (:name, :last_name, :birth_date, :address, :phone_number, :email, :salary_base) " +
                "RETURNING id, name, last_name, birth_date, address, phone_number, email, salary_base";

        Mono<UsersEntity> selectMono = databaseClient.sql(selectSql)
                .bind("email", dto.getEmail())
                .map(this::mapRowToDto)
                .one();

        Mono<UsersEntity> insertMono = databaseClient.sql(insertSql)
                .bind("name", dto.getName())
                .bind("last_name", dto.getLastName())
                .bind("birth_date", dto.getBirthDate())
                .bind("address", dto.getAddress())
                .bind("phone_number", dto.getPhoneNumber())
                .bind("email", dto.getEmail())
                .bind("salary_base", dto.getSalaryBase())
                .map(this::mapRowToDto)
                .one();

        return selectMono
                .flatMap(existing -> Mono.<UsersEntity>error(new DuplicateEmailException(Constants.Messages.DUPLICATE_EMAIL)))
                .switchIfEmpty(insertMono);
    }

    public Mono<UsersEntity> findByEmail(String email) {
        final String selectSql = "SELECT id, name, last_name, birth_date, address, phone_number, email, salary_base " +
                "FROM users WHERE email = :email";
        return databaseClient.sql(selectSql)
                .bind("email", email)
                .map(this::mapRowToDto)
                .one();
    }

    private UsersEntity mapRowToDto(Row row, RowMetadata meta) {
        UsersEntity dto = new UsersEntity();
        dto.setId(row.get("id", Integer.class));
        dto.setName(row.get("name", String.class));
        dto.setLastName(row.get("last_name", String.class));
        dto.setBirthDate(row.get("birth_date", LocalDate.class));
        dto.setAddress(row.get("address", String.class));
        dto.setPhoneNumber(row.get("phone_number", String.class));
        dto.setEmail(row.get("email", String.class));
        dto.setSalaryBase(row.get("salary_base", Long.class));
        return dto;
    }
}