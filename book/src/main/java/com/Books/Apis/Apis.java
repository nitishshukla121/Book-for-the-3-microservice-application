package com.Books.Apis;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.Books.model.Books;

@RestController
@RequestMapping("/books")
public class Apis {

    private final List<Books> booksList = Arrays.asList(
            new Books(1, "Tarun", 420),
            new Books(2, "Arjun", 240),
            new Books(4, "Kiran", 480)
    );

    @GetMapping("/{bookId}")
    public Books getBookById(@PathVariable("bookId") int bookId) {
        return booksList.stream()
            .filter(book -> book.getBookId() == bookId)
            .findFirst()
            .orElse(null);
    }

}
