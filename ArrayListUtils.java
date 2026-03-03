import java.util.ArrayList;

public class ArrayListUtils {

    public interface Predicate<T> {
        boolean test(T item);
    }

    public static <T> void swap(ArrayList<T> list, int i, int j) {
        if (list == null) throw new IllegalArgumentException("list null");
        if (i < 0 || j < 0 || i >= list.size() || j >= list.size()) throw new IndexOutOfBoundsException();
        T tmp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, tmp);
    }

    public static <T extends Comparable<T>> T findMax(ArrayList<T> list) {
        if (list == null) throw new IllegalArgumentException("list null");
        if (list.isEmpty()) return null;
        T max = list.get(0);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i).compareTo(max) > 0) max = list.get(i);
        }
        return max;
    }

    public static <T> ArrayList<T> filter(ArrayList<T> list, Predicate<T> condition) {
        if (list == null) throw new IllegalArgumentException("list null");
        if (condition == null) throw new IllegalArgumentException("condition null");
        ArrayList<T> out = new ArrayList<>();
        for (T item : list) if (condition.test(item)) out.add(item);
        return out;
    }

    public static <T> void reverse(ArrayList<T> list) {
        if (list == null) throw new IllegalArgumentException("list null");
        int i = 0, j = list.size() - 1;
        while (i < j) swap(list, i++, j--);
    }

    public static <T> ArrayList<T> merge(ArrayList<T> a, ArrayList<T> b) {
        ArrayList<T> out = new ArrayList<>();
        if (a != null) out.addAll(a);
        if (b != null) out.addAll(b);
        return out;
    }

    public static <T extends Number> double sum(ArrayList<T> numbers) {
        if (numbers == null) throw new IllegalArgumentException("numbers null");
        double s = 0.0;
        for (T n : numbers) if (n != null) s += n.doubleValue();
        return s;
    }

    public static <T extends Number> double average(ArrayList<T> numbers) {
        if (numbers == null) throw new IllegalArgumentException("numbers null");
        if (numbers.isEmpty()) return 0.0;
        return sum(numbers) / numbers.size();
    }

    public static <T extends Number & Comparable<T>> ArrayList<T> filterAbove(ArrayList<T> numbers, T threshold) {
        if (numbers == null) throw new IllegalArgumentException("numbers null");
        ArrayList<T> out = new ArrayList<>();
        for (T n : numbers) {
            if (n != null && n.compareTo(threshold) > 0) out.add(n);
        }
        return out;
    }

    public static double sumNumbers(ArrayList<? extends Number> numbers) {
        double s = 0.0;
        for (Number n : numbers) if (n != null) s += n.doubleValue();
        return s;
    }

    public static void addNumbers(ArrayList<? super Integer> list) {
        list.add(1);
        list.add(2);
        list.add(3);
    }

    public static void printList(ArrayList<?> list) {
        for (Object o : list) System.out.println(o);
    }
}