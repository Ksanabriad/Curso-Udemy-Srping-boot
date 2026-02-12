package com.indra.curso.springboot.wepapp.springboot_web.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;

import com.indra.curso.springboot.wepapp.springboot_web.models.User;

@Controller
public class UserController {

    @GetMapping("/details")
    public String details(Model model) {
        User user = new User("Kathy", "Sanabria");
        user.setEmail("kathe@gmail.com");
        model.addAttribute("title", "Página de prueba Spring Boot");
        model.addAttribute("user", user);
        return "details";
    }

    @GetMapping("/list")
    public String list(ModelMap model) {
        User user1 = new User("Kathy", "Sanabria");
        User user2 = new User("John", "Doe");
        User user3 = new User("Jane", "Smith");
       /*  List<User> users = new ArrayList<>();
        users.add(user1);
        users.add(user2);
        users.add(user3); */
        List<User> users = Arrays.asList(user1, user2, user3);
        model.addAttribute("users", users);
        model.addAttribute("title", "Listado de usuarios");
        return "list";
    }

}
