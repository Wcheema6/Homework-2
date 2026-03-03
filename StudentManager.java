import java.util.ArrayList;

public class StudentManager {
    private final ArrayList<Student> students;

    public StudentManager() {
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        if (student == null) {
            System.out.println("Cannot add null student.");
            return;
        }
        if (findStudent(student.getStudentId()) != null) {
            System.out.println("Duplicate studentId. Not adding: " + student.getStudentId());
            return;
        }
        students.add(student);
    }

    public boolean removeStudent(String studentId) {
        Student s = findStudent(studentId);
        if (s == null) return false;
        return students.remove(s);
    }

    public Student findStudent(String studentId) {
        if (studentId == null) return null;
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            if (s.getStudentId().equals(studentId)) return s;
        }
        return null;
    }

    public ArrayList<Student> getStudentsByMajor(String major) {
        ArrayList<Student> out = new ArrayList<>();
        if (major == null) return out;
        for (Student s : students) {
            if (s.getMajor().equalsIgnoreCase(major)) out.add(s);
        }
        return out;
    }

    public ArrayList<Student> getStudentsByYear(int year) {
        ArrayList<Student> out = new ArrayList<>();
        for (Student s : students) {
            if (s.getYear() == year) out.add(s);
        }
        return out;
    }

    public ArrayList<Student> getHonorStudents(double minGpa) {
        ArrayList<Student> out = new ArrayList<>();
        for (Student s : students) {
            if (s.getGpa() >= minGpa) out.add(s);
        }
        return out;
    }

    public double getAverageGpa() {
        if (students.isEmpty()) return 0.0;
        double sum = 0.0;
        for (Student s : students) sum += s.getGpa();
        return sum / students.size();
    }

    public double getAverageGpaByMajor(String major) {
        ArrayList<Student> list = getStudentsByMajor(major);
        if (list.isEmpty()) return 0.0;
        double sum = 0.0;
        for (Student s : list) sum += s.getGpa();
        return sum / list.size();
    }

    public void printAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students.");
            return;
        }

        System.out.println("--------------------------------------------------------------------------------------------");
        System.out.printf("%-5s | %-18s | %-25s | %-4s | %-18s | %-4s%n",
                "ID", "Name", "Email", "GPA", "Major", "Year");
        System.out.println("--------------------------------------------------------------------------------------------");

        for (Student s : students) {
            System.out.printf("%-5s | %-18s | %-25s | %-4.2f | %-18s | %-4d%n",
                    s.getStudentId(),
                    trim(s.getFullName(), 18),
                    trim(s.getEmail(), 25),
                    s.getGpa(),
                    trim(s.getMajor(), 18),
                    s.getYear());
        }
        System.out.println("--------------------------------------------------------------------------------------------");
    }

    private String trim(String s, int max) {
        if (s == null) return "";
        if (s.length() <= max) return s;
        return s.substring(0, max - 3) + "...";
    }

    public int getTotalStudents() {
        return students.size();
    }

    public ArrayList<String> getAllMajors() {
        ArrayList<String> majors = new ArrayList<>();
        for (Student s : students) {
            String m = s.getMajor();
            boolean exists = false;
            for (String cur : majors) {
                if (cur.equalsIgnoreCase(m)) { exists = true; break; }
            }
            if (!exists) majors.add(m);
        }
        return majors;
    }

    public ArrayList<Student> getAllStudentsCopy() {
        return new ArrayList<>(students);
    }
}