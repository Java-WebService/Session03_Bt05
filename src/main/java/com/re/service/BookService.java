package com.re.service;

import com.re.entity.Book;

import java.util.List;

public interface BookService {
    List<Book> getAllBooks();

    List<Book> getBookByAuthor(String targetAuthor);

    Book getBookById(Long targetId);

    void addBook(Book newBook);

    void updateBookById(Long targetId, Book updatedBook);

    void deleteBookById(Long targetId);
}
