package edu.steve.java_spring.dto;

import edu.steve.java_spring.model.Users;
import edu.steve.java_spring.model.UserRole;
import lombok.Data;

@Data
public class UserDto {
//    private Integer id;
    private String firstname;
    private String lastname;
    private String name;
    private String email;
    private String roleLabel;
    private Integer roleLevel;

    public static UserDto fromEntity(Users user) {
        UserDto dto = new UserDto();
//        dto.setId(user.getUserId());
        dto.setFirstname(user.getFirstName());
        dto.setLastname(user.getLastName());
        dto.setEmail(user.getEmail());
        dto.setName(
              (user.getFirstName() != null ? user.getFirstName() : "") + " " +
                    (user.getLastName()  != null ? user.getLastName()  : "")
                          .trim());

        // appel de RoleDto.fromEntity au lieu de recopier
        if (!user.getUserRoles().isEmpty()) {
            // on prend le premier UserRole de la collection
            UserRole ur = user.getUserRoles().iterator().next();
            RoleDto rDto = RoleDto.fromEntity(ur.getRole());
            dto.setRoleLabel(rDto.getRoleName());
            dto.setRoleLevel(rDto.getLevel());
        }
        return dto;
    }
}