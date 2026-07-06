package prep;

import java.util.*;

public class StackDemo {
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();

        s.push(12);
        s.push(13);
        s.push(14);
        s.push(15);
        s.pop();

        System.out.println("stack : " + s);
    }
}
