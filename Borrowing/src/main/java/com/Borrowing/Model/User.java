package com.Borrowing.Model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class User {
    private int userId;
    private String name;
    private String email;
    private int borrowedBookId;
}
