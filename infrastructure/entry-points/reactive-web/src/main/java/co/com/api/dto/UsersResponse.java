package co.com.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsersResponse {
    private Integer id;
    private String name;
    private String lastName;
    private String email;
    private Long salaryBase;
}
