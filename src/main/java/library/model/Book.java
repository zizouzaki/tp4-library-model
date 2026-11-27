
package library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Book {

    private String isbn;
    private String title;
    private int year;

    private List<Author> authors;
    private List<Copy> copies;
    private List<Reservation> reservations;

    public Book(String isbn, String title, int year, Author author) {
        this.isbn = isbn;
        this.title = title;
        this.year = year;

        this.authors = new ArrayList<>();
        this.copies = new ArrayList<>();
        this.reservations = new ArrayList<>();

        addAuthor(author);
    }

    public void addAuthor(Author author) {
        if (!authors.contains(author)) {
            authors.add(author);
            author.addBook(this);
        }
    }

    public List<Author> getAuthors() {
        return Collections.unmodifiableList(authors);
    }

    void addCopy(Copy copy) {
        copies.add(copy);
    }

    void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public Reservation firstReservation() {
        if (reservations.isEmpty()) {
            return null;
        }
        return reservations.get(0);
    }

    public int availableCopies() {
        int count = 0;

        for (Copy copy : copies) {
            if (copy.isAvailable()) {
                count++;
            }
        }

        return count;
    }
}
