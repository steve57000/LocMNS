package edu.steve.java_spring.service.role;

import edu.steve.java_spring.model.Role;
import java.util.List;

public interface RoleService {
    List<Role> findAllRoles();
    Role findRoleById(Integer id);
    Role createRole(Role role);
    Role updateRole(Integer id, Role role);
    boolean deleteRole(Integer id);
}
