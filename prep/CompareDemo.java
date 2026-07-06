package prep;

import java.util.*;

public class CompareDemo {
    public static void main(String[] args) {
        Human dev = new Human(32, "DEV");
        Human qc = new Human(72, "QC");

        Comparator<Human> comp = new Comparator<Human>() {
            @Override
            public int compare(Human a, Human b) {
                return a.age < b.age ? 1 : -1;
            }
        };

        List<Human> list = new ArrayList<>();
        list.add(dev);
        list.add(qc);

        Collections.sort(list);
        list.stream().forEach(System.out::println);
        Collections.sort(list, comp);
        list.stream().forEach(System.out::println);
    }
}
