import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class ArrayListOperationsDemo {

    public static void run() {
        System.out.println("=== ArrayList Operations Demo ===");

        
        Student[] arr = {
                new Student("S900", "Zoe", "Alpha", "zoe@u.edu", 3.1, "Math", 1),
                new Student("S901", "Yan", "Beta", "yan@u.edu", 3.9, "CS", 2)
        };

       
        ArrayList<Student> list = new ArrayList<>(Arrays.asList(arr));
        list.add(new Student("S902", "Kim", "Gamma", "kim@u.edu", 2.8, "CS", 3));
        list.remove(0);
        System.out.println("After add/remove: size=" + list.size());

        
        Student[] backToArray = list.toArray(new Student[0]);
        System.out.println("ArrayList -> array length: " + backToArray.length);

        
        ArrayList<Student> big = new ArrayList<>(list);
        big.add(new Student("S903", "Amy", "Delta", "amy@u.edu", 3.7, "CS", 4));
        var sub = big.subList(0, Math.min(2, big.size()));
        sub.remove(0); 
        System.out.println("After subList remove, big size=" + big.size());

        
        Collections.sort(big); 
        System.out.println("Sorted by GPA desc (Comparable):");
        for (Student s : big) System.out.println(s);

        big.sort(Comparator.comparing(Student::getLastName)); 
        System.out.println("Sorted by last name:");
        for (Student s : big) System.out.println(s);

        
        Student target = big.get(0);
        System.out.println("indexOf(target) = " + big.indexOf(target));
        System.out.println("contains(target) = " + big.contains(target));

        
        big.sort(Comparator.comparing(Student::getStudentId));
        int idx = Collections.binarySearch(big, target, Comparator.comparing(Student::getStudentId));
        System.out.println("binarySearch by studentId = " + idx);
    }
}