package data.repositories;

import data.models.BorrowBook;

import java.util.ArrayList;
import java.util.List;

public class BorrowBookRepositoryImpl implements BorrowBookRepository {
    public static List<BorrowBook> borrowbooks = new ArrayList<>();
    private int count;

    @Override
    public void save(BorrowBook borrowbook) {
        borrowbook.setNameOfTheUser(borrowbook.getNameOfTheUser());
        borrowbook.setIdOfTheUser(borrowbook.getIdOfTheUser());
        borrowbook.setBookTitle(borrowbook.getBookTitle());
        borrowbook.setTimeBorrowed(borrowbook.getTimeBorrowed());
        borrowbook.setTimeReturned(borrowbook.getTimeReturned());
        borrowbooks.add(borrowbook);
    }


    @Override
    public BorrowBook findById(int id) {
        for (BorrowBook borrowbook : borrowbooks) {
            if (borrowbook.getIdOfTheUser() == id) {
                return borrowbook;
            }
        }
        return null;
    }

    @Override
    public int findById() {
        return 0;
    }

    @Override
    public List<BorrowBook> findAll() {

        return borrowbooks;
    }

    public List<BorrowBook> deleteById(int id) {
        for (BorrowBook borrowbook : borrowbooks) {
            if (borrowbook.getIdOfTheUser() == id) {
                borrowbooks.remove(borrowbook);
            }
        }
        return null;
    }
}