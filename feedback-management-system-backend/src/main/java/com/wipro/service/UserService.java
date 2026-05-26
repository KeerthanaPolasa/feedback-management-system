package com.wipro.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.DataTransferObj.LoginRequest;
import com.wipro.DataTransferObj.LoginResponse;
import com.wipro.DataTransferObj.RegisterRequest;
import com.wipro.entity.User;
import com.wipro.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    /*
     REGISTER USER
    */

    public User registerUser(
            RegisterRequest request
    ) {

        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        user.setPassword(request.getPassword());

        user.setRole(request.getRole());

        return userRepository.save(user);
    }

    /*
     LOGIN USER
    */

    public LoginResponse login(
            LoginRequest request
    ) {

        System.out.println(
                "LOGIN EMAIL: "
                + request.getEmail()
        );

        System.out.println(
                "LOGIN PASSWORD: "
                + request.getPassword()
        );

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Invalid Email"
                        )
                );

        System.out.println(
                "DATABASE EMAIL: "
                + user.getEmail()
        );

        System.out.println(
                "DATABASE PASSWORD: "
                + user.getPassword()
        );

        /*
         PASSWORD CHECK
        */

        if (
            !user.getPassword()
                 .equals(request.getPassword())
        ) {

            throw new RuntimeException(
                    "Invalid Password"
            );
        }

        /*
         SUCCESS LOGIN
        */

        return new LoginResponse(

                user.getId(),

                user.getName(),

                user.getEmail(),

                user.getRole()
        );
  }

  public java.util.List<User> getAllUsers() {
      return userRepository.findAll();
  }
}