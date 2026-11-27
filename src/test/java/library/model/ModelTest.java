
package library.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ModelTest {

    private static final LocalDate DAY = LocalDate.of(2026, 10, 1);

    private Author author;
    private Book book;
    private Copy copy;
    private Member student;

    @BeforeEach
    void setUp() {
        author = new Author("First author");
        book = new Book("978-0-00-000001-1", "Software Engineering", 2016, author);
        copy = new Copy("C-001", book);
        student = new StudentMember("M-01", "Student 1", "s1@example.org", "L3");
    }

    @Test
    void bookAndAuthorKnowEachOther() {
        assertTrue(book.getAuthors().contains(author));
        assertTrue(author.getBooks().contains(book));
    }

    @Test
    void newCopyIsAvailableAndKnownByBook() {
        Copy newCopy = new Copy("C-002", book);

        assertTrue(newCopy.isAvailable());
        assertEquals(2, book.availableCopies());
    }


@Test
void borrowingLinksLoanToMemberAndCopy() {
    Loan loan = student.borrow(copy, DAY);

    assertTrue(student.getLoans().contains(loan));
    assertEquals(loan, copy.getCurrentLoan());
    assertFalse(copy.isAvailable());
}

    @Test
    void studentCannotBorrowSixthButTeacherCanBorrowTen() {
        for (int i = 0; i < 5; i++) {
            Copy newCopy = new Copy("S-" + i, book);
            student.borrow(newCopy, DAY);
        }

        Copy sixthCopy = new Copy("S-6", book);

        assertThrows(IllegalStateException.class, () -> student.borrow(sixthCopy, DAY));

        Member teacher = new TeacherMember("T-01", "Teacher 1", "t1@example.org", "CS");

        for (int i = 0; i < 10; i++) {
            Copy newCopy = new Copy("T-" + i, book);
            teacher.borrow(newCopy, DAY);
        }

        assertEquals(10, teacher.getLoans().size());
    }

    @Test
    void copyCannotBeBorrowedTwice() {
        student.borrow(copy, DAY);

        Member anotherStudent = new StudentMember(
                "M-02", "Student 2", "s2@example.org", "L3"
        );

        assertThrows(
                IllegalStateException.class,
                () -> anotherStudent.borrow(copy, DAY)
        );
    }

    @Test
    void closingLoanMakesCopyAvailableAndKeepsLoanInHistory() {
        Loan loan = student.borrow(copy, DAY);

        loan.close(DAY.plusDays(5));

        assertTrue(copy.isAvailable());
        assertNull(copy.getCurrentLoan());
        assertTrue(student.getLoans().contains(loan));
    }

    @Test
    void loanIsLateAfterDueDate() {
        Loan loan = student.borrow(copy, DAY);

        assertFalse(loan.isLate(DAY.plusDays(14)));
        assertTrue(loan.isLate(DAY.plusDays(15)));
    }

    @Test
    void collectionGettersCannotBeModified() {
        assertThrows(
                UnsupportedOperationException.class,
                () -> book.getAuthors().clear()
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> author.getBooks().clear()
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> student.getLoans().clear()
        );

        assertThrows(
                UnsupportedOperationException.class,
                () -> student.getReservations().clear()
        );
    }

    @Test
    void reservationsAreKeptInOrder() {
        Member firstStudent = new StudentMember(
                "M-02", "Student 2", "s2@example.org", "L3"
        );

        Member secondStudent = new StudentMember(
                "M-03", "Student 3", "s3@example.org", "L3"
        );

        Reservation first = firstStudent.reserve(book, DAY);
        secondStudent.reserve(book, DAY.plusDays(1));

        assertEquals(first, book.firstReservation());
    }

    @Test
    void onlyAvailableCopyCanBeMarkedLost() {
        student.borrow(copy, DAY);

        assertThrows(
                IllegalStateException.class,
                () -> copy.markLost()
        );

        Copy availableCopy = new Copy("C-003", book);

        assertDoesNotThrow(() -> availableCopy.markLost());

        assertFalse(availableCopy.isAvailable());
    }

    @Test
    void firstReservationIsNullWhenThereAreNoReservations() {
        assertNull(book.firstReservation());
    }

}


