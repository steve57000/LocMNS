package edu.steve.java_spring.service.user;

import edu.steve.java_spring.model.Users;
import edu.steve.java_spring.dao.UsersDao;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    protected UsersDao usersDao;
    protected PasswordEncoder passwordEncoder;

    public UserServiceImpl(PasswordEncoder passwordEncoder, UsersDao usersDao) {
        this.passwordEncoder = passwordEncoder;
        this.usersDao = usersDao;
    }

    @Override
    public Users findUserByEmail(String email) {
        return usersDao.findByEmail(email).orElse(null);
    }

    @Override
    public List<Users> findAllUsers() {
        return usersDao.findAll();
    }

    @Override
    public Users findUserById(Integer id) {
        return usersDao.findById(id).orElse(null);
    }

    @Override
    public Users createUser(Users user) {
        // Vous devez injecter PasswordEncoder ici
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return usersDao.save(user);
    }

    @Override
    public Users updateUser(Integer id, Users user) {
        Users existingUser = findUserById(id);
        if (existingUser != null) {
            existingUser.setFirstName(user.getFirstName());
            existingUser.setLastName(user.getLastName());
            existingUser.setEmail(user.getEmail());
            existingUser.setAddress(user.getAddress());
            existingUser.setPhone(user.getPhone());
            return usersDao.save(existingUser);
        }
        return null;
    }

    @Override
    public boolean deleteUser(Integer id) {
        if (usersDao.existsById(id)) {
            usersDao.deleteById(id);
            return true;
        }
        return false;
    }
}
