package com.Mart.demo.controller;

import com.Mart.demo.model.User;
import com.Mart.demo.model.dto.userDto.AuthResp;
import com.Mart.demo.model.dto.userDto.UserAuth;
import com.Mart.demo.model.dto.userDto.UserCreate;
import com.Mart.demo.model.dto.userDto.UserInfo;
import com.Mart.demo.service.JwtService;
import com.Mart.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    JwtService jwtService;

    @Autowired
    UserService userService;



    @PostMapping("/create")
    public ResponseEntity<UserInfo> create(@RequestBody UserCreate user){
        try{
            userService.CreateUser(user);
            return ResponseEntity.ok(new UserInfo(user.name(), user.email()));
        }catch(DataIntegrityViolationException e){
            throw new DataIntegrityViolationException("Bad Request");
        }

    }

    @PostMapping("/login")
    public ResponseEntity<AuthResp> login(@RequestBody UserAuth auth ){
        User user = userService.Verify(auth);
        if(user==null)return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        String token = jwtService.generateToken(user.getEmail());
        return ResponseEntity.ok(new AuthResp(token,user.getEmail()));
    }

    @GetMapping("/allUsers")
    public List<UserInfo> allUsers(){
        return userService.getAlluser();
    }
}