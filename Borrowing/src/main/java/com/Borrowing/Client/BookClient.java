package com.Borrowing.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.Borrowing.Model.Books;

@FeignClient(name = "book")  // matches spring.application.name in book-service
public interface BookClient {

    @GetMapping("/books/{id}")
    Books getBookById(@PathVariable("id") int id);
}
