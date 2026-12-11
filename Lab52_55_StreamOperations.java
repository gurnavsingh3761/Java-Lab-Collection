package labs;

import java.util.*;

public class Lab52_55_StreamOperations {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(3, 8, 2, 8, 5, 10, 1, 6);
        System.out.println("Original: " + numbers);
        System.out.println("filter even: " + numbers.stream().filter(n -> n % 2 == 0).toList());
        System.out.println("map squares: " + numbers.stream().map(n -> n*n).toList());
        System.out.println("sorted: " + numbers.stream().sorted().toList());
        System.out.println("distinct: " + numbers.stream().distinct().toList());
        System.out.println("limit(4): " + numbers.stream().limit(4).toList());
        System.out.println("skip(3): " + numbers.stream().skip(3).toList());
        System.out.println("count: " + numbers.stream().count());
        System.out.println("min: " + numbers.stream().min(Integer::compareTo).orElseThrow());
        System.out.println("max: " + numbers.stream().max(Integer::compareTo).orElseThrow());
        System.out.println("findFirst: " + numbers.stream().findFirst().orElseThrow());
        System.out.println("anyMatch > 9: " + numbers.stream().anyMatch(n -> n > 9));
        System.out.println("sum/reduce: " + numbers.stream().reduce(0, Integer::sum));

        int loopSum = 0;
        for (int n : numbers) if (n % 2 == 0) loopSum += n;
        int streamSum = numbers.stream().filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue).sum();
        System.out.println("Even sum with loop=" + loopSum + ", with stream=" + streamSum);
    }
}
