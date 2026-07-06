package prep;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IterateDemo {
    public static void main(String[] arg) {
        Human dev = new Human(32, "DEV");
        Human qc = new Human(72, "QC");

        List<Human> list = new ArrayList<>();
        list.add(dev);
        list.add(qc);

        list.stream().map(Human::getName).forEach(System.out::println);

        Iterator<Human> iterator = list.iterator();

        while (iterator.hasNext()) {
            Human human = iterator.next();
            System.out.println(human);
        }
    }
}
