package co.com.model.users;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsersRes {
    private Integer id;
    private String name;
    private String lastName;
    private String email;
    private Long salaryBase;
}
