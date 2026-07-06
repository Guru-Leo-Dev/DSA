package prep;

import java.util.*;

public class QueueDequeDemo {
    public static void main(String[] args) {

        Queue<Integer> q = new LinkedList<>();

        q.offer(4);
        q.offer(9);
        q.offer(12);

        q.peek();

        q.poll();

        q.peek();

        System.out.println(q);
        System.out.println(q.peek());

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(4);
        pq.offer(2);
        pq.offer(3);

        pq.poll();

        System.out.println("pq : " + pq);

        Deque<Integer> dq = new ArrayDeque<>();
        dq.offerFirst(3);
        dq.offerLast(7);
        dq.offer(6);
        dq.offerFirst(10);
        dq.push(66);
        dq.pop();

        System.out.println("dq - > "+ dq);


    }
}
