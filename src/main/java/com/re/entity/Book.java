package com.re.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//id, title, author, year, available
@Getter
@Setter
@NoArgsConstructor
public class Book {
    private Long id;
    private String title;
    private String author;
    private Integer year;
    private Boolean available;

    public Book(Long id, String title, String author, Integer year, Boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.available = available;
    }
}
