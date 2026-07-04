package edu.steve.java_spring.service.user_role;

import edu.steve.java_spring.dao.UserRoleDao;
import edu.steve.java_spring.model.UserRole;
import edu.steve.java_spring.model.UserRoleId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserRoleServiceImpl implements UserRoleService {

    protected UserRoleDao userRoleDao;

    @Autowired
    public UserRoleServiceImpl(UserRoleDao userRoleDao) {
        this.userRoleDao = userRoleDao;
    }

    @Override
    public List<UserRole> findAllUserRoles() {
        return userRoleDao.findAll();
    }

    @Override
    public UserRole findUserRoleById(UserRoleId id) {
        Optional<UserRole> userRole = userRoleDao.findById(id);
        return userRole.orElse(null);
    }

    @Override
    public UserRole createUserRole(UserRole userRole) {
        return userRoleDao.save(userRole);
    }

    @Override
    public UserRole updateUserRole(UserRoleId id, UserRole userRole) {
        if (userRoleDao.existsById(id)) {
            userRole.setId(id);
            return userRoleDao.save(userRole);
        }
        return null;
    }

    @Override
    public boolean deleteUserRole(UserRoleId id) {
        if (userRoleDao.existsById(id)) {
            userRoleDao.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public int getUserHighestRoleLevel(Integer userId) {
        List<UserRole> roles = userRoleDao.findByUser_UserId(userId);
        return roles.stream()
                .mapToInt(userRole -> userRole.getRole().getLevel())
                .max()
                .orElse(0);
    }
}
