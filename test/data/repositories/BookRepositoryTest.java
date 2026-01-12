package data.repositories;

import data.models.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

class BookRepositoryTest {
   BookRepositoryImpl bookRepository;
    Book book;

    @BeforeEach
    public void setUp(){
        bookRepository = new BookRepositoryImpl();
        book = new Book();
    }

    @Test
    public void testEmptyBookRepository() {
        assertEquals(0, bookRepository.findAll().size());
    }

    @Test
    public void canAddBook_countIsOneTest(){
        book.setBookID(1);
        book.setAuthor("emma");
        book.setTitle("fairy tales");
        bookRepository.save(book);

        assertEquals("emma",book.getAuthor());
        assertEquals(1, bookRepository.findAll().size());
    }

    @Test
    public void canFindBookById(){
        book.setBookID(1);
        bookRepository.save(book);
        assertEquals(book ,bookRepository.findById(1));
    }

    @Test
    public void DeleteById(){
        book.setBookID(1);
        bookRepository.save(book);
        assertEquals(book ,bookRepository.findById(1));
    }

    @Test
    public void Delete(){
        assertEquals(0,bookRepository.findAll().size());
    }


}