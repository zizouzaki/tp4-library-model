package library.model;

public class TeacherMember extends Member {

    private String department;

    public TeacherMember(String memberNumber, String name,
                         String email, String department) {
        super(memberNumber, name, email);
        this.department = department;
    }

    @Override
    public int maxLoans() {
        return 10;
    }

    public String getDepartment() {
        return department;
    }
}