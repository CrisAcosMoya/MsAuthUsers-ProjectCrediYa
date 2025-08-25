package co.com.r2dbc.users;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("users")
public class UsersEntity {

    @Id
    private Integer id;

    private String name;

    private String lastName;

    private LocalDate birthDate;

    private String address;

    private String phoneNumber;

    private String email;

    private Long salaryBase;
}
