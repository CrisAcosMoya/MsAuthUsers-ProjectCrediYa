package co.com.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsersRequest {
    private String name;
    private String lastName;
    private String birthDate; // ISO: "yyyy-MM-dd" en el request; lo convertimos a LocalDate
    private String address;
    private String phoneNumber;
    private String email;
    private Long salaryBase;
}