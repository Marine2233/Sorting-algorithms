package sorts;

import java.time.LocalDate;

public class Book {
    private String name;
    private String author;
    private LocalDate date;

    public Book(String author, LocalDate date, String name) {
        this.author = author;
        this.date = date;
        this.name = name;
    }

    @Override
    public String toString() {
        return name +
                " " + author + " "+ date;
    }

    public LocalDate getYear() {
        return date;
    }
}
