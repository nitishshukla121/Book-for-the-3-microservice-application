package com.User.Rest;

import java.util.*;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.User.Model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@RestController
@RequestMapping("/users")
public class RestAPIs {

    private final List<User> userList = Arrays.asList(
        new User(1, "Tarun", "tarun@mail.com"),
        new User(2, "Arjun", "arjun@mail.com"),
        new User(5, "Kiran", "kiran@mail.com")
    );

    @GetMapping
    public List<User> getAllUsers() {
        return userList;
    }

    @GetMapping("/{userId}")
    public User getUserById(@PathVariable int userId) {
        return userList.stream()
                .filter(user -> user.getUserId() == userId)
                .findFirst()
                .orElse(null);
    }
}
