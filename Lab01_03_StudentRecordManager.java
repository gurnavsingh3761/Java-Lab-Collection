package labs;

import java.util.*;

public class Lab01_03_StudentRecordManager {
    static class Student {
        int rollNo; String name; int marks;
        Student(int rollNo, String name, int marks) {
            this.rollNo = rollNo; this.name = name; this.marks = marks;
        }
        public String toString() {
            return "Roll=" + rollNo + ", Name=" + name + ", Marks=" + marks;
        }
    }

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        Map<Integer, Student> byRoll = new HashMap<>();
        Map<String, Student> byName = new HashMap<>();

        add(students, byRoll, byName, new Student(103, "Aman", 82));
        add(students, byRoll, byName, new Student(101, "Simran", 94));
        add(students, byRoll, byName, new Student(102, "Ravi", 76));

        System.out.println("All students:");
        students.forEach(System.out::println);
        System.out.println("\\nSearch by roll 102: " + byRoll.get(102));
        System.out.println("Search by name Aman: " + byName.get("Aman"));

        Student s = byRoll.get(103);
        if (s != null) { s.name = "Aman Kumar"; byName.remove("Aman"); byName.put(s.name, s); }
        System.out.println("\\nAfter update: " + byRoll.get(103));

        students.removeIf(st -> st.rollNo == 102);
        byRoll.remove(102); byName.remove("Ravi");

        students.sort(Comparator.comparingInt(st -> st.marks));
        System.out.println("\\nAfter delete and sort by marks:");
        students.forEach(System.out::println);
    }

    private static void add(List<Student> list, Map<Integer, Student> rolls,
                            Map<String, Student> names, Student s) {
        if (rolls.containsKey(s.rollNo) || names.containsKey(s.name))
            throw new IllegalArgumentException("Duplicate roll number or name");
        list.add(s); rolls.put(s.rollNo, s); names.put(s.name, s);
    }
}
