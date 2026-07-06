package prep;

import java.util.*;
import java.util.stream.Collectors;

public class StreamDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println(list.stream().filter(a -> a % 2 == 0).sorted().map(a -> a * 2).reduce(0, (a, b) -> a + b));

        List<Integer> random = new ArrayList<>();
        random.add(4);
        random.add(12);
        random.add(45);
        random.add(2);
        random.add(1);

        List<String> names = Arrays.asList("Arjun", "Meera", "Kiran", "Divya", "Ravi");

        System.out.println("map :: " + names.stream().collect(Collectors.groupingBy(String::length)));

        System.out.println("third largest : " + random.stream().sorted(Comparator.reverseOrder()).skip(2).findFirst().orElse(0));

        int min = list.stream().min(Integer::compareTo).get();

        System.out.println("count : "+ list.stream().collect(Collectors.counting()));

    }
}
