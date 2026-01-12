package data.repositories;

import data.models.BorrowBook;

import java.util.List;

public interface BorrowBookRepository {
    void save(BorrowBook borrowBook);
    BorrowBook findById(int id);
    int findById();
    List<BorrowBook> findAll();
    List<BorrowBook> deleteById(int id);
}


