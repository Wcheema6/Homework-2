import java.util.ArrayList;
import java.util.Random;

public class ArrayListVsArrayDemo {

    public static void run() {
        System.out.println("=== ArrayList vs Array Demo ===");

        
        Student[] fixed = new Student[2];
        fixed[0] = new Student("S800", "A", "A", "a@u.edu", 3.0, "CS", 1);
        fixed[1] = new Student("S801", "B", "B", "b@u.edu", 3.1, "CS", 1);
        System.out.println("Fixed array length = " + fixed.length);
        System.out.println("To add more than 2, you'd need to create a new bigger array and copy.");

        
        ArrayList<Student> dyn = new ArrayList<>();
        dyn.add(fixed[0]);
        dyn.add(fixed[1]);
        dyn.add(new Student("S802", "C", "C", "c@u.edu", 3.2, "CS", 1));
        System.out.println("ArrayList size after adding 3rd = " + dyn.size());

        
        int n = 10_000;
        Random r = new Random(42);

        ArrayList<Student> list = new ArrayList<>();
        long t1 = System.nanoTime();
        for (int i = 0; i < n; i++) {
            list.add(new Student("S" + i, "First" + i, "Last" + i, "s" + i + "@u.edu", (i % 40) / 10.0, "CS", 2));
        }
        long t2 = System.nanoTime();

        long t3 = System.nanoTime();
        double dummy = 0;
        for (int i = 0; i < 1000; i++) {
            dummy += list.get(r.nextInt(n)).getGpa();
        }
        long t4 = System.nanoTime();

        System.out.printf("Add 10,000 to ArrayList: %.2f ms%n", (t2 - t1) / 1_000_000.0);
        System.out.printf("Access 1,000 random: %.2f ms (dummy=%.2f)%n", (t4 - t3) / 1_000_000.0, dummy);

        System.out.println("Summary:");
        System.out.println("- Arrays have fixed length, very fast direct indexing.");
        System.out.println("- ArrayLists resize automatically, easier for add/remove/resize logic.");
    }
}