import java.util.Objects;

public class Student implements Comparable<Student> {
    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private double gpa;    
    private String major;
    private int year;      

    public Student(String studentId, String firstName, String lastName, String email,
                   double gpa, String major, int year) {
        setStudentId(studentId);
        setFirstName(firstName);
        setLastName(lastName);
        setEmail(email);
        setGpa(gpa);
        setMajor(major);
        setYear(year);
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) {
        if (studentId == null || studentId.trim().isEmpty()) throw new IllegalArgumentException("studentId required");
        this.studentId = studentId.trim();
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty()) throw new IllegalArgumentException("firstName required");
        this.firstName = firstName.trim();
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) throw new IllegalArgumentException("lastName required");
        this.lastName = lastName.trim();
    }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) throw new IllegalArgumentException("email required");
        this.email = email.trim();
    }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) {
        if (gpa < 0.0 || gpa > 4.0) throw new IllegalArgumentException("gpa must be 0.0 to 4.0");
        this.gpa = gpa;
    }

    public String getMajor() { return major; }
    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) throw new IllegalArgumentException("major required");
        this.major = major.trim();
    }

    public int getYear() { return year; }
    public void setYear(int year) {
        if (year < 1 || year > 4) throw new IllegalArgumentException("year must be 1..4");
        this.year = year;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f, major='%s', year=%d}",
                studentId, getFullName(), email, gpa, major, year);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;
        Student other = (Student) obj;
        return Objects.equals(this.studentId, other.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    @Override
    public int compareTo(Student other) {
        int byGpa = Double.compare(other.gpa, this.gpa); 
        if (byGpa != 0) return byGpa;
        return this.studentId.compareTo(other.studentId);
    }
}