
package library.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ScenarioTest {

    @Test
    void libraryTestScenario() {

        LocalDate day1 = LocalDate.of(2026, 10, 1);
        LocalDate day2 = LocalDate.of(2026, 10, 2);

        // Create two authors
        Author author1 = new Author("Author 1");
        Author author2 = new Author("Author 2");

        // Create one book with two authors
        Book book = new Book(
                "978-0-00-000001-1",
                "Software Engineering",
                2016,
                author1
        );

        book.addAuthor(author2);

        // Create two copies
        Copy copy1 = new Copy("C-001", book);
        Copy copy2 = new Copy("C-002", book);

        // Create a student and a teacher
        Member student = new StudentMember(
                "M-01", "Student 1", "s1@example.org", "L3"
        );

        Member teacher = new TeacherMember(
                "T-01", "Teacher 1", "t1@example.org", "CS"
        );

        // Student borrows the two copies
        Loan loan1 = student.borrow(copy1, day1);
        Loan loan2 = student.borrow(copy2, day1);

        // Teacher reserves the book the next day
        Reservation reservation = teacher.reserve(book, day2);

        // Check authors
        assertEquals(2, book.getAuthors().size());
        assertTrue(author1.getBooks().contains(book));
        assertTrue(author2.getBooks().contains(book));

        // Check student loans and copies
        assertTrue(student.getLoans().contains(loan1));
        assertTrue(student.getLoans().contains(loan2));
        assertEquals(loan1, copy1.getCurrentLoan());
        assertEquals(loan2, copy2.getCurrentLoan());

        // Check reservation
        assertTrue(teacher.getReservations().contains(reservation));
        assertEquals(reservation, book.firstReservation());

        // Both copies are borrowed
        assertEquals(0, book.availableCopies());
    }
}
