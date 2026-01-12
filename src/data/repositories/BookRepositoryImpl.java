package data.repositories;

import data.models.Book;

import java.util.ArrayList;
import java.util.List;

public class BookRepositoryImpl implements BookRepository {
    private static List<Book> books = new ArrayList<>();
    private int count;

    @Override
    public Book save(Book book) {
        book.setBookID(book.getBookID());
        book.setAuthor(book.getAuthor());
        book.setTitle(book.getTitle());
        books.add(book);
       return book;
    }

    @Override
    public Book findById(int id) {
        for (Book book : books) {
            if(book.getBookID() == id) {
                return book;
            }
        }
        return null;
    }

    @Override
    public List<Book> findAll() {
        return books;
    }

    @Override
    public List<Book> deleteById(int id) {
        for (Book book : books) {
            if(book.getBookId() == id) {
                return books;
            }
        }
        return null;
    }

    @Override
    public void deleteAll() {
    }


    @Override
    public void delete(Book book) {
        for (Book book1 : books) {
            if(book1.getBookID() == book.getBookID()) {
                books.remove(book1);
            }
        }
    }

    @Override
    public long count() {
        return books.size();
    }
}