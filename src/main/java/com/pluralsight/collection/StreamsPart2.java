package com.pluralsight.collection;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsPart2 {
    private List<Person> people;

    public StreamsPart2() {
        people = new ArrayList<>();
        // Sample data to test - adjust as needed for your original project
        people.add(new Person("Alice", 25));
        people.add(new Person("Bob", 30));
        people.add(new Person("Charlie", 18));
        people.add(new Person("David", 40));
        people.add(new Person("Eve", 22));
    }

    // Step 1: Name search using stream and filter
    public List<String> searchNames(String searchTerm) {
        return people.stream()
                .filter(person -> person.getName().contains(searchTerm))
                .map(Person::getName)
                .collect(Collectors.toList());
    }

    // Step 2: Average age using map and reduce
    public double calculateAverageAge() {
        if (people.isEmpty()) return 0.0;
        int sum = people.stream()
                .map(Person::getAge)
                .reduce(0, Integer::sum);
        return (double) sum / people.size();
    }

    // Step 3: Oldest age using stream methods
    public int getOldestAge() {
        return people.stream()
                .mapToInt(Person::getAge)
                .max()
                .orElse(0);
    }

    // Step 3: Youngest age using stream methods
    public int getYoungestAge() {
        return people.stream()
                .mapToInt(Person::getAge)
                .min()
                .orElse(0);
    }

    public static void main(String[] args) {
        StreamsPart2 app = new StreamsPart2();

        // Test name search (e.g., search for "a")
        List<String> names = app.searchNames("a");
        System.out.println("Names containing 'a': " + names);

        // Test average age
        System.out.println("Average age: " + app.calculateAverageAge());

        // Display oldest and youngest
        System.out.println("Age of the oldest person: " + app.getOldestAge());
        System.out.println("Age of the youngest person: " + app.getYoungestAge());
    }
}