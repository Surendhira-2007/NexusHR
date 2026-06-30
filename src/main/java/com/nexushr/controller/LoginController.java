package com.nexushr.controller;

import com.nexushr.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginPage(Model model) {

        model.addAttribute("user", new User());

        return "login";
    }
}