package com.abhijeet.user.User_Service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private Environment environment;

    @GetMapping("/{id}")
    public String getUser(@PathVariable int id){

//        return "user[id =" + id + "name = abhijeet]";
        return "User from port: " + environment.getProperty("local.server.port");
    }
}
