package edu.steve.java_spring.dto;

import lombok.Data;
import edu.steve.java_spring.model.Role;

@Data
public class RoleDto {
    private Integer id;
    private Integer level;
    private String roleName;

    public static RoleDto fromEntity(Role role) {
        RoleDto dto = new RoleDto();
        dto.setId(role.getRoleId());
        dto.setLevel(role.getLevel());
        dto.setRoleName(role.getRoleName());
        return dto;
    }
}
