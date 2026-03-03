import java.util.ArrayList;
import java.util.Collections;

public class GenericList<T extends Comparable<? super T>> {
    private final ArrayList<T> items = new ArrayList<>();

    public void add(T item) { items.add(item); }
    public T get(int index) { return items.get(index); }
    public boolean remove(T item) { return items.remove(item); }
    public int size() { return items.size(); }
    public boolean isEmpty() { return items.isEmpty(); }
    public void clear() { items.clear(); }
    public boolean contains(T item) { return items.contains(item); }
    public ArrayList<T> getAll() { return new ArrayList<>(items); }

    public void addAll(ArrayList<T> other) {
        if (other != null) items.addAll(other);
    }

   
    public <U extends T> void addAllFrom(GenericList<U> other) {
        if (other == null) return;
        items.addAll(other.getAll());
    }

    
    public void sort() {
        Collections.sort(items);
    }

    
    public T findMax() {
        if (items.isEmpty()) return null;
        T max = items.get(0);
        for (int i = 1; i < items.size(); i++) {
            if (items.get(i).compareTo(max) > 0) max = items.get(i);
        }
        return max;
    }
}