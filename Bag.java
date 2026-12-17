import java.util.ArrayList;
import java.util.Objects;

// This Represents a standard bag data structure that will allow
// for duplicate elements and does not require them to be in a specific order
public class Bag<T> {

    // This stores the elements within the bag
    private ArrayList<T> items;

    // This Constructor will initializes an empty bag
    public Bag() {
        items = new ArrayList<>();
    }

    // This adds an element to the bag and allows for duplicates
    public void add(T item) {
        items.add(item);
    }

    // This removes one occurrence of an element if it exists
    public void remove(T item) {
        items.remove(item);
    }

    // This checks whether an element exists within the bag
    public boolean contains(T item) {
        return items.contains(item);
    }

    // This will counts the number of occurrences of an element
    public int count(T item) {
        int total = 0;

        for (T element : items) {
            if (Objects.equals(element, item)) {
                total++;
            }
        }

        return total;
    }

    // This displays the current contents of the bag
    public void printBag() {
        System.out.println(items);
    }
}
