Answers to Questions

a) Why is the constructor of Loan not public?
The constructor is not public to restrict direct loan creation and make Member.borrow() the normal controlled way to
create a loan. This method checks that the member can borrow and that the copy is available. Otherwise, invalid loans or
inconsistent relationships could be created.


b) How does the code guarantee the multiplicity 1.. of a book’s authors? 
Which multiplicity cannot be guaranteed by constructors, 
and how can it be checked?

The multiplicity 1..* on the Author side cannot be fully guaranteed by constructors
An Author can be created without being associated with any Book
This can be checked after creating the objects by verifying that each Author is associated with at least one Book


c) Why do the getters return unmodifiable views of collections?
Unmodifiable views prevent external code from changing internal collections directly. This protects the relationships
between objects and keeps the model consistent.


d) Why does the code use isLate(LocalDate today)? Is the diagram wrong?
The method receives today so the current date is explicit and tests can use different dates. The diagram is not wrong; it
shows the operation in a simplified form.


e) What happens when a student becomes a teacher? Propose another design.
With inheritance, an existing StudentMember object cannot simply change its class into TeacherMember. One alternative
is to use a single Member class with a member type or loan limit that can be changed.


f) Which associations are bidirectional? What does a bidirectional association cost?
The bidirectional associations are Author–Book, Book–Copy, Member–Loan, Copy–Loan, Member–Reservation, and
Book–Reservation. They require both ends to be updated whenever a relationship changes, which adds code and requires
care to keep the two sides consisten
