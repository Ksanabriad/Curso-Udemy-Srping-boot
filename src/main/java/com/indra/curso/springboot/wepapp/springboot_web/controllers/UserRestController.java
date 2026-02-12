package com.indra.curso.springboot.wepapp.springboot_web.controllers;

//import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.indra.curso.springboot.wepapp.springboot_web.models.User;
import com.indra.curso.springboot.wepapp.springboot_web.models.dto.UserDto;

@RestController
@RequestMapping("/api")
public class UserRestController {

    @GetMapping("/details-map")
    public UserDto detailsMap() {
        UserDto userDto = new UserDto();
        User user = new User("Kathy", "Sanabria");
        userDto.setUser(user);
        userDto.setTitle("Página de prueba Spring Boot");
        return userDto;
    }

    @GetMapping("list")
    public List<User> list() {
        User user1 = new User("Kathy", "Sanabria");
        User user2 = new User("John", "Doe");
        User user3 = new User("Jane", "Smith");

        List<User> users=Arrays.asList(user1,user2,user3);

        // List<User> users = new ArrayList<>();
        // users.add(user1);
        // users.add(user2);
        // users.add(user3);
        return users;
    };

    @GetMapping("/details")
    public Map<String, Object> details() {
        User user1 = new User("Kathy", "Sanabria");
        Map<String, Object> response = new HashMap<>();
        response.put("title", "Página de prueba Spring Boot");
        response.put("user", user1);
        return response;
    }

}
