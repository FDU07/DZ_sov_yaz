public class Teacher extends Employer {
    private String subject;

    public Teacher(String fullName, double salary, int hireYear, String education, String subject) {
        super(fullName, salary, hireYear, education);
        this.subject = subject;
    }
}
