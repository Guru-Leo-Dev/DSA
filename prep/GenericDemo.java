package prep;

import java.util.*;

class Sample {

    public void printList(List<? extends Number> list) {
        list.stream().forEach(System.out::println);
    }

    public void multiply(List<? super Integer> list) {
        System.out.println(list.stream().map(a -> (Integer) a).reduce(1, (a, b) -> a * b));
    }

}

public class GenericDemo {
    public static void main(String[] arg) {

        List<Integer> list = new ArrayList<>();
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        List<Double> doubleList = new ArrayList<>();
        doubleList.add(2d);
        doubleList.add(3d);
        doubleList.add(4d);
        doubleList.add(5d);

        List<Long> longList = new ArrayList<>();
        longList.add(2l);
        longList.add(3l);
        longList.add(4l);
        longList.add(5l);

        Sample sam = new Sample();
        sam.printList(list);
        sam.printList(doubleList);
        sam.printList(longList);
        sam.multiply(list);

    }
}
