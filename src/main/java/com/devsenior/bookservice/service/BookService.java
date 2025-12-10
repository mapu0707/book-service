package com.devsenior.bookservice.service;

import java.util.List;

import com.devsenior.bookservice.model.Book;

public interface BookService {

    List<Book>findAll();

    Book findById(String id);

    Book create(Book info);

    Book update(String id, Book ifo);
    
    void delete(String id);
}
