package com.book.clase3.service;

import java.util.List;
import com.book.clase3.model.Book;

public interface BookService {
    List<Book> findAll();

    Book findById(String id);

    Book create(Book info);

    Book update(String id, Book info);

    void delete(String id);
}