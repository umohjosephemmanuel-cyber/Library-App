package data.models;

public class BorrowBook {
    private String nameOfTheUser;
    private int idOfTheUser;
    private String bookTitle;
    private String timeBorrowed;
    private String timeReturned;

    public String getNameOfTheUser() {
        return nameOfTheUser;
    }

    public void setNameOfTheUser(String nameOfTheUser) {
        this.nameOfTheUser = nameOfTheUser;
    }

    public int getIdOfTheUser() {
        return idOfTheUser;
    }

    public void setIdOfTheUser(int idOfTheUser) {
        this.idOfTheUser = idOfTheUser;
    }


    public  String getTimeBorrowed() {
        return timeBorrowed;
    }

    public void setTimeBorrowed(String timeBorrowed) {
        this.timeBorrowed = timeBorrowed;
    }

    public String getTimeReturned() {
        return timeReturned;
    }

    public void setTimeReturned(String timeReturned) {
        this.timeReturned = timeReturned;
    }

    public void setBookTitle(String bookTitle) {
      this.bookTitle = bookTitle;
    }

    public void setLibraryCardId(int libraryCardId) {
        this.idOfTheUser = libraryCardId;
    }

    public String getBookTitle() {
        return "Red Fox";
    }
}
