
package library.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Member {

    private String memberNumber;
    private String name;
    private String email;

    private List<Loan> loans;
    private List<Reservation> reservations;

    public Member(String memberNumber, String name, String email) {
        this.memberNumber = memberNumber;
        this.name = name;
        this.email = email;
        this.loans = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public abstract int maxLoans();

    public boolean canBorrow() {
        int count = 0;

        for (Loan loan : loans) {
            if (loan.isActive()) {
                count++;
            }
        }

        return count < maxLoans();
    }

    public Loan borrow(Copy copy, LocalDate date) {
        if (!canBorrow() || !copy.isAvailable()) {
            throw new IllegalStateException("Cannot borrow this copy");
        }

        return new Loan(this, copy, date);
    }

    public Reservation reserve(Book book, LocalDate date) {
        return new Reservation(this, book, date);
    }

    void addLoan(Loan loan) {
        loans.add(loan);
    }

    void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public String getMemberNumber() {
        return memberNumber;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }

    public List<Reservation> getReservations() {
        return Collections.unmodifiableList(reservations);
    }
}
