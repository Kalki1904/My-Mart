package com.Mart.demo.service;


import com.Mart.demo.model.User;
import com.Mart.demo.model.dto.UserAuth;
import com.Mart.demo.model.dto.UserInfo;
import com.Mart.demo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;


@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public void CreateUser(@PathVariable User user){

            user.setPassWord(encoder.encode(user.getPassWord()));
        try {
            userRepo.save(user);
        }catch (DataIntegrityViolationException e){
            throw new RuntimeException(e);
        }
    }

    public User Verify(UserAuth auth){
            User user = userRepo.findByEmail(auth.email());
            if(user==null)return null;
            if(encoder.matches(auth.password(),user.getPassWord()))return user;
            else{
                return null;
            }
    }

    public List<UserInfo> getAlluser() {
        return userRepo.findAll().stream().map(user -> new UserInfo(user.getName(),user.getEmail())).toList();
    }

    public User getUser(int id){
        return userRepo.findById(id).orElse(null);
    }
}
