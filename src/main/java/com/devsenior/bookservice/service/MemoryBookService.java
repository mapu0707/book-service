package com.devsenior.bookservice.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.devsenior.bookservice.model.Book;

@Service
public class MemoryBookService implements BookService {

    private List<Book> books = new ArrayList<>();

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public Book findById(String id) {
        return books.stream()
                .filter(b -> b.getIsbn().equalsIgnoreCase(id))
                .peek(System.out::println) // Para imprimir cada uno de los elementos que pasaron
                .findFirst()
                .orElse(null);
    }

    @Override
    public Book create(Book info) {
        books.add(info);
        return info;
    }

    @Override
    public Book update(String id, Book info) {
        var book = findById(id);
        if (book != null) {
            book.setIsbn(info.getIsbn());
            book.setTitle(info.getTitle());
            book.setAuthor(info.getAuthor());
        }
        return book;
    }

    @Override
    public void delete(String id) {
        books = books.stream()
                .filter(b -> b.getIsbn().equalsIgnoreCase(id))
                .toList();
    }

}
