package com.padaria.kauan.business_service;

import com.padaria.kauan.infrastructure.entitys.User;
import com.padaria.kauan.repository.UserRepository;
import com.padaria.kauan.role.UserRole;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class AuthorizationService {

    private final UserRepository repository;

    public AuthorizationService(UserRepository repository) {
        this.repository = repository;
    }

    public boolean userExists(String login) {
        return repository.findByUsername(login) !=null;
    }

    public void registerUser(String login, String password, String roleStr){
        if(userExists(login)){
            throw new RuntimeException("usuario ja existe");
        }

        String encryptedPassword = new BCryptPasswordEncoder().encode(password);
        UserRole roleEnum;
        try {
            roleEnum = UserRole.valueOf(roleStr.toUpperCase());
        }catch (IllegalArgumentException e){
            throw new RuntimeException("role invalido! Use ADMIN ou USER.");
        }
        String Login = null;
        User newUser = new User(Login, encryptedPassword, roleEnum);
        repository.save(newUser);
    }

    public User FindByLogin(String login){return repository.findByUsername(login);}
}





