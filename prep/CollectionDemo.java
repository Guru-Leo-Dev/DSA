package prep;

import java.util.*;
import java.util.Map.Entry;

public class CollectionDemo {
    public static void main(String[] args) {

        Map<String, Human> map = new HashMap<>();
        List<Human> list = new ArrayList<>();
        list.add(new Human(12, "Leo"));
        list.add(new Human(45, "Keo"));
        list.add(new Human(16, "Meo"));

        int[] arr = new int[list.size()];
        int i = 0;
        for (Human a : list) {
            map.put(a.getName(), a);
            arr[i++] = a.age;
        }

        List<String> names = list.stream().map(Human::getName).toList();

        names.stream().forEach(System.out::println);

        System.out.println("value of leo " + map.get("Leo"));

        for (String key : map.keySet()) {
            System.out.println("key : " + key);
        }

        for (Human value : map.values()) {
            System.out.println("value : " + value);
        }
        for (Entry<String, Human> entry : map.entrySet()) {
            System.out.println("entry : " + entry);
        }

        for (int j : arr) {
            System.out.println("item : " + j);
        }

        Set<String> set = new HashSet<>();
        Set<String> treeSet = new TreeSet<>();

        set.addAll(list.stream().map(Human::getName).toList());

        set.stream().forEach(System.out::println);

        List<Integer> nums = List.of(1, 2, 3, 4, 5);
        List<Integer> randomNums = List.of(22, 2, 22, 2, 33, 33, 3, 3);

        nums.stream().forEach(System.out::println);

        nums.stream().filter((a) -> a % 2 == 0).forEach(System.out::println);
        System.out.println("---------------------------------------------------");
        randomNums.stream().distinct().forEach(System.out::println);

        System.out.println("---------------------------------------------------");
        nums.stream().map(a -> a * 2).forEach(System.out::println);

        System.out.println("---------------------------------------------------");
        System.out.println(nums.stream().reduce(20, (a, b) -> a + b));
    }
}
