package edu.steve.java_spring.service.role;

import edu.steve.java_spring.dao.RoleDao;
import edu.steve.java_spring.model.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    public RoleServiceImpl(RoleDao roleDao) {
        this.roleDao = roleDao;
    }

    protected RoleDao roleDao;

    @Override
    public List<Role> findAllRoles() {
        return roleDao.findAll();
    }

    @Override
    public Role findRoleById(Integer id) {
        Optional<Role> role = roleDao.findById(id);
        return role.orElse(null);
    }

    @Override
    public Role createRole(Role role) {
        return roleDao.save(role);
    }

    @Override
    public Role updateRole(Integer id, Role role) {
        Role existingRole = findRoleById(id);
        if (existingRole != null) {
            existingRole.setRoleName(role.getRoleName());
            existingRole.setRoleDescription(role.getRoleDescription());
            existingRole.setLevel(role.getLevel());
            return roleDao.save(existingRole);
        }
        return null;
    }

    @Override
    public boolean deleteRole(Integer id) {
        if (roleDao.existsById(id)) {
            roleDao.deleteById(id);
            return true;
        }
        return false;
    }
}

