package com.Borrowing.Model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class BorrowingInfo {
    private User user;
    private Books book;
}
