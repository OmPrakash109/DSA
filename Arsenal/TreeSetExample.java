import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>();

        // Add elements to the TreeSet
        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);

        // Retrieve the first and last elements
        int firstElement = numbers.first();
        int lastElement = numbers.last();

        // Display the numbers in TreeSet
        System.out.println("Numbers in TreeSet: " + numbers);
        System.out.println("First Element: " + firstElement);
        System.out.println("Last Element: " + lastElement);

        // Retrieve elements lower than a specific value
        int lowerElement = numbers.lower(30); // Element just below 30
        System.out.println("Element lower than 30: " + lowerElement);

        // Retrieve elements higher than a specific value
        int higherElement = numbers.higher(30); // Element just above 30
        System.out.println("Element higher than 30: " + higherElement);

        // Retrieve floor and ceiling
        int floorElement = numbers.floor(25); // Largest element <= 25
        int ceilingElement = numbers.ceiling(25); // Smallest element >= 25
        System.out.println("Floor of 25: " + floorElement);
        System.out.println("Ceiling of 25: " + ceilingElement);

        // Remove an element
        boolean isRemoved = numbers.remove(30); // Remove element 30
        System.out.println("Is 30 removed? " + isRemoved);
        System.out.println("Numbers after removal: " + numbers);

        // Iterate through TreeSet
        System.out.println("Iterating through TreeSet:");
        for (Integer num : numbers) {
            System.out.println(num);
        }
    }
}
