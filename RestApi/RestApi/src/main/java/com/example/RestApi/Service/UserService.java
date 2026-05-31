package com.example.RestApi.Service;

import com.example.RestApi.Repository.UserRepo;
import com.example.RestApi.model.User;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
 @Autowired
 private AuthenticationManager authenticationmanager;
 @Autowired
 private JwtService jwtservice;

    @Autowired
    private UserRepo repo;
    BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);
    public void register(User user) {
      user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);
    }


    public String  verify(User user) {
        Authentication authentication=authenticationmanager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(),user.getPassword()));
        if(authentication.isAuthenticated()){
            return jwtservice.generateToken(user.getUsername());
        }
        else{
            return "failure";
        }
    }
}
