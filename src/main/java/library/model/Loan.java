
package library.model;

import java.time.LocalDate;

public class Loan {

    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    private Member member;
    private Copy copy;

    Loan(Member member, Copy copy, LocalDate loanDate) {
        this.member = member;
        this.copy = copy;
        this.loanDate = loanDate;
        this.dueDate = loanDate.plusDays(14);

        member.addLoan(this);
        copy.addLoan(this);
    }

    public void close(LocalDate date) {
        returnDate = date;
        copy.closeLoan();
    }

    public boolean isLate(LocalDate today) {
        return today.isAfter(dueDate);
    }

    boolean isActive() {
        return returnDate == null;
    }
}
