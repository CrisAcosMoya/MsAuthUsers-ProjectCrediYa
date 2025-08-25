package co.com.r2dbc.mapper;

import co.com.model.users.Users;
import co.com.r2dbc.users.UsersEntity;

public class UsersMapper {

    public static UsersEntity toDTO(Users domain) {
        UsersEntity dto = new UsersEntity();
        dto.setId(domain.getId());
        dto.setName(domain.getName());
        dto.setLastName(domain.getLastName());
        dto.setBirthDate(domain.getBirthDate());
        dto.setAddress(domain.getAddress());
        dto.setPhoneNumber(domain.getPhoneNumber());
        dto.setEmail(domain.getEmail());
        dto.setSalaryBase(domain.getSalaryBase());
        return dto;
    }

    public static Users toDomain(UsersEntity dto) {
        return Users.builder()
                .id(dto.getId())
                .name(dto.getName())
                .lastName(dto.getLastName())
                .birthDate(dto.getBirthDate())
                .address(dto.getAddress())
                .phoneNumber(dto.getPhoneNumber())
                .email(dto.getEmail())
                .salaryBase(dto.getSalaryBase())
                .build();
    }
}
