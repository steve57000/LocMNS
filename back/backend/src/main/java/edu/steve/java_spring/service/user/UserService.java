package edu.steve.java_spring.service.user;

import edu.steve.java_spring.model.Users;
import java.util.List;

public interface UserService {
    List<Users> findAllUsers();
    Users findUserById(Integer id);
    Users createUser(Users user);
    Users updateUser(Integer id, Users user);
    boolean deleteUser(Integer id);

    Users findUserByEmail(String email);
}
