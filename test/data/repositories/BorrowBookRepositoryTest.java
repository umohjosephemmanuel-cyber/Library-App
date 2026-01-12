package data.repositories;


import data.models.BorrowBook;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class BorrowBookRepositoryTest {
    BorrowBookRepositoryImpl borrowBookRepository;
    BorrowBook borrowbook;

    @BeforeEach
    void setUp(){
        borrowBookRepository = new BorrowBookRepositoryImpl();
        borrowbook  = new BorrowBook();


    }

    @Test
    public void AddLibraryCardDetails_CountIsOneTest(){
        borrowbook.setLibraryCardId(55555);
        borrowbook.setNameOfTheUser("Mr James");
        borrowbook.setBookTitle("Red Fox");
        borrowbook.setIdOfTheUser(12345);
        borrowbook.setTimeBorrowed("60s:35m:09am:10d/12m/2025y");
        borrowbook.setTimeReturned("2025y/12m/11d:12am:15m:38s");
        borrowBookRepository.save(borrowbook);

        Assertions.assertEquals(12345, borrowbook.getIdOfTheUser());
        //assertEquals(55555,borrowbook.getBookTitle());
    }


    @Test
    public void BorrowedBook_FindById(){
        borrowbook.setLibraryCardId(55555);
        borrowBookRepository.save(borrowbook);
        assertEquals(55555, borrowBookRepository.findById(55555).getIdOfTheUser());
    }

    @Test
    public void BorrowBook_DeleteById(){
        borrowbook.setLibraryCardId(55555);
        borrowBookRepository.save(borrowbook);
        assertEquals(55555, borrowBookRepository.findById(55555).getIdOfTheUser());
    }

    @Test
    public void BorrowBook_FindAll(){
        borrowbook.setLibraryCardId(55555);
        borrowBookRepository.save(borrowbook);
        List<BorrowBook> borrowBooks = borrowBookRepository.findAll();
        assertEquals(1,borrowBooks.size());
        //assertEquals(55555, borrowBooks.getFirst().getIdOfTheUser());
    }


}
