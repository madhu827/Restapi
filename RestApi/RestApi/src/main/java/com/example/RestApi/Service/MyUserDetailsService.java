package com.example.RestApi.Service;

import com.example.RestApi.Repository.UserRepo;
import com.example.RestApi.model.User;
import com.example.RestApi.model.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.security.Principal;

@Service
public class MyUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepo repo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=repo.findByUsername(username);
        if(user==null){
            System.out.println("user not found exception");
            throw new UsernameNotFoundException("user not found");
        }
        return  new UserPrincipal(user);
    }
}
