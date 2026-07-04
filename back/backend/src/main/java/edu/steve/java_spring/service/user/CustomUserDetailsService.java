package edu.steve.java_spring.service.user;

import edu.steve.java_spring.dao.UsersDao;
import edu.steve.java_spring.model.Users;
import edu.steve.java_spring.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsersDao usersDao;

    @Autowired
    public CustomUserDetailsService(UsersDao usersDao) {
        this.usersDao = usersDao;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Users user = usersDao.findByEmail(email)
              .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        // Récupérer les rôles depuis user.getUserRoles()
        List<GrantedAuthority> authorities = user.getUserRoles().stream()
              .map(ur -> new SimpleGrantedAuthority(ur.getRole().getRoleName()))
              .collect(Collectors.toList());

        return new CustomUserDetails(user, authorities);
    }
}
