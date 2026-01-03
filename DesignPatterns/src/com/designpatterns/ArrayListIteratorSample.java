package com.designpatterns;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListIteratorSample {
    public static void main(String[] args) {
        // Create an ArrayList of String objects
        ArrayList<String> fruits = new ArrayList<>();

        // Add elements to the ArrayList
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Grape");

        System.out.println("Original ArrayList: " + fruits);

        // Get an Iterator for the ArrayList
        Iterator<String> iterator = fruits.iterator();

        System.out.println("\nIterating through the ArrayList using Iterator:");

        // Loop through the ArrayList using the Iterator
        while (iterator.hasNext()) {
            String fruit = iterator.next(); // Get the next element
            System.out.println(fruit);

            // Example of removing an element during iteration (optional)
            // If you want to remove an element, use iterator.remove()
            if (fruit.equals("Banana")) {
                iterator.remove(); // Removes the last element returned by next()
                System.out.println("(Removed Banana)");
            }
        }

        System.out.println("\nArrayList after iteration (and potential removal): " + fruits);
    }
}