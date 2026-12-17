public class BagTest {

    public static void main(String[] args) {

        // This creates a Bag instance that stores String elements
        Bag<String> fruitBag = new Bag<>();

        // This will add elements to the bag, including duplicates
        fruitBag.add("Apple");
        fruitBag.add("Banana");
        fruitBag.add("Apple");
        fruitBag.add("Orange");
        fruitBag.add("Banana");
        fruitBag.add("Grape");

        // This will display the original contents of the bag
        System.out.println("Original Bag Contents:");
        fruitBag.printBag();

        // This will test whether specific elements exist in the bag
        System.out.println("\nTesting the Contains Method:");
        System.out.println("Contains Apple: " + fruitBag.contains("Apple"));
        System.out.println("Contains Banana: " + fruitBag.contains("Banana"));
        System.out.println("Contains Mango: " + fruitBag.contains("Mango"));

        // This will count the occurrences of a specific elements
        System.out.println("\nTesting the Count Method:");
        System.out.println("Apple Count: " + fruitBag.count("Apple"));
        System.out.println("Banana Count: " + fruitBag.count("Banana"));
        System.out.println("Orange Count: " + fruitBag.count("Orange"));
        System.out.println("Mango Count: " + fruitBag.count("Mango"));

        // This removes one occurrence of Apple from the bag
        System.out.println("\nRemoving One Occurrence of the item 'Apple'.");
        fruitBag.remove("Apple");

        // This will display the updated contents of the bag
        System.out.println("\nUpdated Bag Contents:");
        fruitBag.printBag();

        // This will test the 'contains' method after removing the Apple element
        System.out.println("\nTesting Contains After Removal:");
        System.out.println("Contains Apple: " + fruitBag.contains("Apple"));

        // This will test the 'count' method after removing the Apple element
        System.out.println("\nTesting Count After Removal:");
        System.out.println("Apple Count: " + fruitBag.count("Apple"));
    }
}