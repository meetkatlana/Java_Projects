package org.example;

public class Book_Data {
    private int book_id;
    private String book_title;
    private BookStatus book_status;

    public Book_Data(int book_id, String book_title) {
        this.book_id = book_id;
        this.book_title = book_title;
        this.book_status =  BookStatus.AVAILABLE;
    }

    public int getBook_id() {
        return book_id;
    }

    public String getBook_title() {
        return book_title;
    }

    public BookStatus getBook_status() {
        return book_status;
    }

    public void setBook_status(BookStatus book_status) {
        this.book_status = book_status;
    }
}
