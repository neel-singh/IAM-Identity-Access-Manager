package com.example.IAM.Identity.Access.Manager.Service;

import com.example.IAM.Identity.Access.Manager.DTO.Request.UserRequestDto;
import com.example.IAM.Identity.Access.Manager.Entity.Roles;
import com.example.IAM.Identity.Access.Manager.Entity.User;
import com.example.IAM.Identity.Access.Manager.Repository.RolesRepository;
import com.example.IAM.Identity.Access.Manager.Repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class UserService {

    private final RolesRepository rolesRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;

    public UserService(RolesRepository rolesRepository, UserRepository userRepository, PasswordEncoder encoder){
        this.rolesRepository = rolesRepository;
        this.userRepository = userRepository;
        this.encoder = encoder;
    }



    // User Registration
    public User registerUser(UserRequestDto user){

        String name = user.getUserName();

        if (userRepository.findByUserName(name).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        User newUser = new User();

        Roles defaultRole = rolesRepository.findByRoles("USER")
                .orElseThrow(() -> new RuntimeException("USER role not found"));

        Set<Roles> defaultRoles = new HashSet<>();
        defaultRoles.add(defaultRole);

        newUser.setUserName(user.getUserName());

        String encryptedPassword = encoder.encode(user.getPassword());
        newUser.setPassword(encryptedPassword);

        newUser.setRoles(defaultRoles);

        return userRepository.save(newUser);
    }



    // findByUserName
    public User findByUserName(String userName){
        return userRepository.findByUserName(userName)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }



    // findById
    public User findByUserId(int id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("user not found"));
    }


    // login will be handel by Spring Security

}
