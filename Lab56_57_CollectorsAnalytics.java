package labs;

import java.util.*;
import java.util.stream.*;

public class Lab56_57_CollectorsAnalytics {
    static class Student {
        String name; String department; int marks;
        Student(String n, String d, int m) { name=n; department=d; marks=m; }
        public String toString() { return name + "(" + marks + ")"; }
    }
    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("Asha","CSE",88), new Student("Ravi","ECE",52),
                new Student("Meena","CSE",91), new Student("Kabir","ECE",39),
                new Student("Noor","IT",76));

        List<Student> list = students.stream().collect(Collectors.toList());
        Set<String> names = students.stream().map(s -> s.name).collect(Collectors.toSet());
        String joined = students.stream().map(s -> s.name)
                .collect(Collectors.joining(", "));
        Map<String,List<Student>> groups = students.stream()
                .collect(Collectors.groupingBy(s -> s.department));
        Map<Boolean,List<Student>> passFail = students.stream()
                .collect(Collectors.partitioningBy(s -> s.marks >= 40));

        System.out.println("toList: " + list);
        System.out.println("toSet: " + names);
        System.out.println("joining: " + joined);
        System.out.println("groupingBy department: " + groups);
        System.out.println("partitioningBy pass/fail: " + passFail);
        System.out.println("count: " + students.stream().count());
        System.out.println("average marks: " + students.stream()
                .collect(Collectors.averagingInt(s -> s.marks)));
        IntSummaryStatistics stats = students.stream()
                .collect(Collectors.summarizingInt(s -> s.marks));
        System.out.println("min=" + stats.getMin() + ", max=" + stats.getMax()
                + ", average=" + stats.getAverage());
    }
}
