package com.Mart.demo.service;


import com.Mart.demo.model.User;
import com.Mart.demo.model.dto.userDto.UserAuth;
import com.Mart.demo.model.dto.userDto.UserCreate;
import com.Mart.demo.model.dto.userDto.UserDetail;
import com.Mart.demo.model.dto.userDto.UserInfo;
import com.Mart.demo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;


@Service
public class UserService {
    @Autowired
    UserRepo userRepo;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public void CreateUser(@PathVariable UserCreate userNew){
            User user = new User();
            user.setPassWord(encoder.encode(userNew.password()));
            user.setName(userNew.name());
            user.setAddress(userNew.address());
            user.setEmail(userNew.email());
            user.setPhoneNumber(userNew.phone());
        try {
            userRepo.save(user);
        }catch (DataIntegrityViolationException e){
            throw new DataIntegrityViolationException("");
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

    public UserDetails UserDetails(UserAuth auth){
        User user = userRepo.findByEmail(auth.email());
        return org.springframework.security.core.userdetails.User.withUsername(user.getEmail()).password(user.getPassWord())
                .roles(user.getRoles()).build();
    }

    public List<UserInfo> getAlluser() {
        return userRepo.findAll().stream().map(user -> new UserInfo(user.getName(),user.getEmail())).toList();
    }

    public User getUser(int id){
        return userRepo.findById(id).orElse(null);
    }
}
