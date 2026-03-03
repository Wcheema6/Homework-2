import java.util.ArrayList;

public class StudentManagementSystemMain {

    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        CourseManager cm = new CourseManager();
        EnrollmentManager em = new EnrollmentManager(cm);
        ReportGenerator rg = new ReportGenerator();

       
        sm.addStudent(new Student("S001", "Alice", "Smith", "alice@university.edu", 3.8, "Computer Science", 2));
        sm.addStudent(new Student("S002", "Bob", "Jones", "bob@university.edu", 3.5, "Mathematics", 3));
        sm.addStudent(new Student("S003", "Charlie", "Brown", "charlie@university.edu", 3.9, "Computer Science", 2));
        sm.addStudent(new Student("S004", "Dina", "Lee", "dina@university.edu", 2.9, "Biology", 1));
        sm.addStudent(new Student("S005", "Evan", "Kim", "evan@university.edu", 3.2, "Computer Science", 4));
        sm.addStudent(new Student("S006", "Fatima", "Ali", "fatima@university.edu", 3.7, "Mathematics", 2));
        sm.addStudent(new Student("S007", "Gabe", "Lopez", "gabe@university.edu", 2.5, "History", 3));
        sm.addStudent(new Student("S008", "Hana", "Patel", "hana@university.edu", 3.1, "Computer Science", 1));
        sm.addStudent(new Student("S009", "Ian", "Ng", "ian@university.edu", 3.6, "Physics", 4));
        sm.addStudent(new Student("S010", "Jade", "Wong", "jade@university.edu", 3.4, "Computer Science", 3));

        
        Course c1 = new Course("CISC1115", "Intro to Programming", 3, "Dr. Green", 30);
        Course c2 = new Course("CISC3130", "Data Structures", 3, "Dr. Smith", 30);
        Course c3 = new Course("CISC3310", "Algorithms", 3, "Dr. Smith", 25);
        Course c4 = new Course("MATH101", "Calculus I", 4, "Dr. Johnson", 25);
        Course c5 = new Course("MATH201", "Linear Algebra", 3, "Dr. Johnson", 25);

        c2.addPrerequisite("CISC1115");
        c3.addPrerequisite("CISC3130");
        c5.addPrerequisite("MATH101");

        cm.addCourse(c1);
        cm.addCourse(c2);
        cm.addCourse(c3);
        cm.addCourse(c4);
        cm.addCourse(c5);

        
        em.enrollStudent("S001", "CISC1115", "Fall 2024");
        em.enrollStudent("S001", "MATH101", "Fall 2024");
        em.enrollStudent("S002", "MATH101", "Fall 2024");
        em.enrollStudent("S003", "CISC1115", "Fall 2024");
        em.enrollStudent("S003", "CISC3130", "Spring 2025"); 
        em.enrollStudent("S006", "MATH101", "Fall 2024");
        em.enrollStudent("S010", "CISC1115", "Fall 2024");

        
        System.out.println("\nAll enrollments (copy IDs if needed):");
        em.printAllEnrollments();

        
        em.assignGrade("E001", "A"); 
        em.assignGrade("E002", "B"); 
        em.assignGrade("E003", "A"); 
        em.assignGrade("E004", "B"); 
        em.assignGrade("E006", "C"); 

        System.out.println("\nStudents table:");
        sm.printAllStudents();
        System.out.printf("Average GPA (student-record): %.2f%n", sm.getAverageGpa());

        System.out.println("\nEnrollment GPA for S001 (from grades): " + em.calculateStudentGpa("S001"));

        System.out.println("\nAvailable courses for S001:");
        ArrayList<Course> available = cm.getAvailableCourses("S001", sm, em);
        for (Course c : available) System.out.println("- " + c.getCourseCode());

        
        System.out.println();
        rg.generateStudentReport("S001", sm, em, cm);
        System.out.println();
        rg.generateCourseReport("MATH101", cm, em);
        System.out.println();
        rg.generateMajorReport("Computer Science", sm);
        System.out.println();
        rg.generateHonorRollReport(sm, 3.7);

        
        System.out.println("\n=== Generics Demo ===");
        ArrayList<Integer> ints = new ArrayList<>();
        ints.add(10); ints.add(20); ints.add(30);
        System.out.println("Sum: " + ArrayListUtils.sum(ints));
        System.out.println("Average: " + ArrayListUtils.average(ints));
        System.out.println("Above 15: " + ArrayListUtils.filterAbove(ints, 15));

        ArrayList<Number> nums = new ArrayList<>();
        ArrayListUtils.addNumbers(nums);
        System.out.println("After addNumbers(? super Integer): " + nums);
        System.out.println("sumNumbers(? extends Number): " + ArrayListUtils.sumNumbers(nums));

        
        GenericStack<String> stack = new GenericStack<>();
        stack.push("First");
        stack.push("Second");
        System.out.println("Stack pop: " + stack.pop());

        GenericQueue<Integer> queue = new GenericQueue<>();
        queue.enqueue(10);
        queue.enqueue(20);
        System.out.println("Queue dequeue: " + queue.dequeue());

        
        ArrayList<Pair<String, Double>> courseGrades = new ArrayList<>();
        courseGrades.add(new Pair<>("CISC1115", 4.0));
        courseGrades.add(new Pair<>("MATH101", 3.0));
        System.out.println("Pairs courseGrades: " + courseGrades);

        
        System.out.println();
        ArrayListOperationsDemo.run();
        System.out.println();
        ArrayListVsArrayDemo.run();
    }
}