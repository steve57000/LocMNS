package edu.steve.java_spring.service.user_role;

import edu.steve.java_spring.model.UserRole;
import edu.steve.java_spring.model.UserRoleId;
import java.util.List;

public interface UserRoleService {
    List<UserRole> findAllUserRoles();
    UserRole findUserRoleById(UserRoleId id);
    UserRole createUserRole(UserRole userRole);
    UserRole updateUserRole(UserRoleId id, UserRole userRole);
    boolean deleteUserRole(UserRoleId id);

    int getUserHighestRoleLevel(Integer userId);
}
