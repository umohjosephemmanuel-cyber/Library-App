package data.models;

public class Book {
    private String title;
    private String author;
    private int bookID;
    private String description;
    private int  pages;
    private Genre genre;
    private String edition;
    private String quantity;
    private String nameOfTheUser;


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        author = author;
    }

    public int getBookID() {
        return bookID;
    }

    public void setBookID(int bookID) {
        bookID = bookID;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        description = description;
    }

    public int getPages() {
        return pages;
    }

    public void setPages(int pages) {
        pages = pages;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        genre = genre;
    }

    public String getEdition() {
        return edition;
    }

    public void setEdition(String edition) {
        edition = edition;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        quantity = quantity;
    }

    public int getBookId() {
        return 1;
    }

    public void setLibraryCardId(int libraryCardId) { 
        libraryCardId = libraryCardId;
    }

    public void setNameOfTheUser(String nameOfTheUser) {
        nameOfTheUser = nameOfTheUser;
    }

    public void setBookTitle(String bookTitle) {
        bookTitle = bookTitle;
    }

    public void setIdOfTheUser(int idOfTheUser) {
        idOfTheUser = idOfTheUser;
    }

    public void setTimeBorrowed(String timeBorrowed) {
        timeBorrowed = timeBorrowed;
    }

    public void setTimeReturned(String timeReturned) {
        timeReturned = timeReturned;
        
    }

    public String getBookTitle() {
        return title;
    }

    public String getNameOfTheUser() {
        return nameOfTheUser;
    }
}





