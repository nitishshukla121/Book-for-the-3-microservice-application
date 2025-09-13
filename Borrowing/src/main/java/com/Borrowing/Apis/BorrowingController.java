package com.Borrowing.Apis;

import com.Borrowing.Client.BookClient;
import com.Borrowing.Client.UserClient;
import com.Borrowing.Model.Books;
import com.Borrowing.Model.BorrowingInfo;
import com.Borrowing.Model.User;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrow")
@RequiredArgsConstructor
public class BorrowingController {

    private final UserClient userClient;
    private final BookClient bookClient;

    @GetMapping("/user/{userId}")
    public BorrowingInfo getBorrowInfo(@PathVariable("userId") int userId) {
        User user = userClient.getUserById(userId);
        Books book = bookClient.getBookById(userId);
        return new BorrowingInfo(user, book);
    }
}
