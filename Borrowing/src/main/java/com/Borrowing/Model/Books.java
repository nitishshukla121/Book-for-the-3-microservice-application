package com.Borrowing.Model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Books {
    private int bookId;
    private String author;
    private int price;
}
