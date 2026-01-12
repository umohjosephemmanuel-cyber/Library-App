package data.repositories;

import data.models.Book;

import java.util.List;

public interface BookRepository {
    Book save(Book book);
    Book findById(int id);
    List<Book> findAll();
    List<Book> deleteById(int id);
    void deleteAll();
    void delete(Book book);
    long count();



}

