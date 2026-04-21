package ru.vsu.cs.course1;

import java.util.Deque;
import java.util.ArrayDeque;

public class TaskLogic {

    public static void rearrangeQueue(Deque<Integer> queue) {
        Deque<Integer> negative;
        Deque<Integer> zero;
        Deque<Integer> positive;

        if (queue instanceof SimpleDeque) {
            negative = new SimpleDeque<>();
            zero = new SimpleDeque<>();
            positive = new SimpleDeque<>();
        } else {
            negative = new ArrayDeque<>();
            zero = new ArrayDeque<>();
            positive = new ArrayDeque<>();
        }

        while (!queue.isEmpty()) {
            int x = queue.poll();
            if (x < 0) {
                negative.add(x);
            } else if (x == 0) {
                zero.add(x);
            } else {
                positive.add(x);
            }
        }

        while (!negative.isEmpty()) {
            queue.add(negative.poll());
        }
        while (!zero.isEmpty()) {
            queue.add(zero.poll());
        }
        while (!positive.isEmpty()) {
            queue.add(positive.poll());
        }
    }

    static void solve(Deque<Integer> stack, Deque<Integer> queue) {

    }
}