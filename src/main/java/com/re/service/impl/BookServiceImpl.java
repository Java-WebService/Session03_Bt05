package com.re.service.impl;

import com.re.entity.Book;
import com.re.repository.BookRepository;
import com.re.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;


    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAllBooks();
    }

    @Override
    public List<Book> getBookByAuthor(String targetAuthor) {
        return bookRepository.findBookByAuthor(targetAuthor);
    }

    @Override
    public Book getBookById(Long targetId) {
        return bookRepository.findBookById(targetId);
    }

    @Override
    public void addBook(Book newBook) {
        bookRepository.insertBook(newBook);
    }

    @Override
    public void updateBookById(Long targetId, Book updatedBook) {
        bookRepository.updateBook(targetId, updatedBook);
    }

    @Override
    public void deleteBookById(Long targetId) {
        bookRepository.deleteBook(targetId);
    }
}
