package com.Borrowing.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.Borrowing.Model.User;

@FeignClient(name = "user")
public interface UserClient {

    @GetMapping("/users/{id}")
    User getUserById(@PathVariable("id") int id);
}
