
package com.marvelxcodes.rideshare.controller;

import java.util.Map;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.marvelxcodes.rideshare.model.UserModel;


@Controller
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("register")
    public void registerUser() {

    }

    @PostMapping("login")
    public Map<String, Object> loginUser(@RequestBody UserModel user) {

        String encodedPassword = passwordEncoder.
        

        return Collections.singletonMap("token", token);
    }
}
