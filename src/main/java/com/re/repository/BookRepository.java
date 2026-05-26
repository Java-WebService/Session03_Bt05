package com.re.repository;

import com.re.entity.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {
    private final List<Book> books;
    private long nextId = 6L;

    public BookRepository() {
        books = new ArrayList<>();

        books.add(new Book(1L, "Đắc Nhân Tâm", "Dale Carnegie", 1936, true));
        books.add(new Book(2L, "Nhà Giả Kim", "Paulo Coelho", 1988, true));
        books.add(new Book(3L, "Số Đỏ", "Vũ Trọng Phụng", 1936, false));
        books.add(new Book(4L, "Mắt Biếc", "Nguyễn Nhật Ánh", 1990, true));
        books.add(new Book(5L, "Dế Mèn Phiêu Lưu Ký", "Tô Hoài", 1941, false));
    }

    public List<Book> findAllBooks(){
        return books;
    }

    public List<Book> findBookByAuthor(String targetAuthor){
        if(targetAuthor.isBlank())  return books;

        return books.stream()
                .filter(book -> book.getAuthor().toLowerCase().contains(targetAuthor.toLowerCase())).toList();
    }

    public Book findBookById(Long targetId){
        return books.stream()
                .filter(book -> book.getId().equals(targetId))
                .findFirst()
                .orElse(null);
    }

    public void insertBook(Book newBook){
        if (newBook.getId() == null) {
            newBook.setId(nextId++);
        }
        books.add(newBook);
    }

    public void updateBook(Long targetId, Book updatedBook){
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId().equals(targetId)) {
                updatedBook.setId(targetId);
                books.set(i, updatedBook);
                return;
            }
        }
    }

    public void deleteBook(Long targetId){
        books.removeIf(book -> book.getId().equals(targetId));
    }
}
