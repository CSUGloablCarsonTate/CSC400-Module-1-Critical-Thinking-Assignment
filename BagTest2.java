public class BagTest2 {

    public static void main(String[] args) {

        // Creates a Bag instance that stores String elements
        Bag<String> fruitBag = new Bag<>();

        // Adds elements to the bag, including duplicates
        fruitBag.add("Apple");
        fruitBag.add("Banana");
        fruitBag.add("Orange");
        fruitBag.add("Grape");
        fruitBag.add("Apple");
        fruitBag.add("Banana");
        fruitBag.add("Orange");
        fruitBag.add("Banana");
        fruitBag.add("Apple");
        fruitBag.add("Grape");
        fruitBag.add("Banana");
        fruitBag.add("Orange");
        fruitBag.add("Apple");
        fruitBag.add("Banana");

        // This will display the original contents of the bag
        System.out.println("Original Bag Contents:");
        fruitBag.printBag();

        // This will test whether specific elements exist in the bag
        System.out.println("\nTesting the Contains Method:");
        System.out.println("Contains Apple: " + fruitBag.contains("Apple"));
        System.out.println("Contains Banana: " + fruitBag.contains("Banana"));
        System.out.println("Contains Orange: " + fruitBag.contains("Orange"));
        System.out.println("Contains Grape: " + fruitBag.contains("Grape"));
        System.out.println("Contains Mango: " + fruitBag.contains("Mango"));

        // This will count the occurrences of specific elements
        System.out.println("\nTesting the Count Method:");
        System.out.println("Apple Count: " + fruitBag.count("Apple"));
        System.out.println("Banana Count: " + fruitBag.count("Banana"));
        System.out.println("Orange Count: " + fruitBag.count("Orange"));
        System.out.println("Grape Count: " + fruitBag.count("Grape"));
        System.out.println("Mango Count: " + fruitBag.count("Mango"));

        // Removing two occurrences of Banana from the bag
        System.out.println("\nRemoving Two Occurrences of the item 'Banana'.");
        fruitBag.remove("Banana");
        fruitBag.remove("Banana");

        // Removing one occurrence of Orange from the bag
        System.out.println("Removing One Occurrence of the item 'Orange'.");
        fruitBag.remove("Orange");

        // Removing both occurrences of Grape from the bag
        System.out.println("Removing Two Occurrences of the item 'Grape'.");
        fruitBag.remove("Grape");
        fruitBag.remove("Grape");

        // This will display the updated contents of the bag
        System.out.println("\nUpdated Bag Contents:");
        fruitBag.printBag();

        // This will test the 'contains' method after removing elements
        System.out.println("\nTesting Contains After Removal:");
        System.out.println("Contains Banana: " + fruitBag.contains("Banana"));
        System.out.println("Contains Orange: " + fruitBag.contains("Orange"));
        System.out.println("Contains Grape: " + fruitBag.contains("Grape"));

        // This will test the 'count' method after removing elements
        System.out.println("\nTesting Count After Removal:");
        System.out.println("Banana Count: " + fruitBag.count("Banana"));
        System.out.println("Orange Count: " + fruitBag.count("Orange"));
        System.out.println("Grape Count: " + fruitBag.count("Grape"));
    }
}