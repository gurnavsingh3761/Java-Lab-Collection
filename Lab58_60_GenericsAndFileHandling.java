package labs;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Lab58_60_GenericsAndFileHandling {
    static class Box<T> {
        private T value;
        void store(T value) { this.value = value; }
        T get() { return value; }
    }
    static class Repository<T> {
        private final List<T> items = new ArrayList<>();
        void add(T item) { items.add(item); }
        List<T> getAll() { return new ArrayList<>(items); }
    }
    static class Student {
        int id; String name; int marks;
        Student(int id, String name, int marks) { this.id=id; this.name=name; this.marks=marks; }
        public String toString() { return id + "," + name + "," + marks; }
    }

    public static void main(String[] args) throws IOException {
        Box<String> textBox = new Box<>(); textBox.store("Generics are reusable");
        Box<Integer> numberBox = new Box<>(); numberBox.store(100);
        System.out.println(textBox.get());
        System.out.println(numberBox.get());

        Path input = Path.of("students.csv");
        Path output = Path.of("students_updated.csv");
        if (!Files.exists(input)) {
            Files.write(input, List.of("id,name,marks", "1,Asha,88", "2,Ravi,72", "3,Meena,95"));
            System.out.println("Created sample input file: " + input.toAbsolutePath());
        }

        Repository<Student> repository = new Repository<>();
        try (BufferedReader reader = Files.newBufferedReader(input)) {
            String line; boolean header = true;
            while ((line = reader.readLine()) != null) {
                if (header) { header = false; continue; }
                String[] parts = line.split(",", -1);
                if (parts.length != 3) { System.out.println("Skipping invalid row: " + line); continue; }
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    int marks = Integer.parseInt(parts[2].trim());
                    if (name.isEmpty() || marks < 0 || marks > 100)
                        throw new IllegalArgumentException("Invalid student values");
                    repository.add(new Student(id,name,marks));
                } catch (RuntimeException ex) {
                    System.out.println("Skipping invalid row: " + line + " (" + ex.getMessage() + ")");
                }
            }
        }

        // Search and update operation.
        List<Student> updated = repository.getAll();
        for (Student s : updated) if (s.id == 2) s.marks = 80;
        try (BufferedWriter writer = Files.newBufferedWriter(output)) {
            writer.write("id,name,marks"); writer.newLine();
            for (Student s : updated) {
                writer.write(s.toString()); writer.newLine();
            }
        }
        System.out.println("Updated records written to: " + output.toAbsolutePath());
        updated.forEach(System.out::println);
    }
}
