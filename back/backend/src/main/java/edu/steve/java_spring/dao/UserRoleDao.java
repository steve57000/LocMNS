package edu.steve.java_spring.dao;

import edu.steve.java_spring.model.UserRole;
import edu.steve.java_spring.model.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRoleDao extends JpaRepository<UserRole, UserRoleId> {
    List<UserRole> findByUser_UserId(Integer userId);
}

