package ru.vsu.cs.course1;

import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        WindowDemo.main(args);

        Deque<Integer> standardStack = new ArrayDeque<Integer>();
        Deque<Integer> standardQueue = new ArrayDeque<Integer>();

        Deque<Integer> myStack = new SimpleDeque<Integer>();
        Deque<Integer> myQueue = new SimpleDeque<Integer>();

        int[] data = {5, -3, 0, 8, -2, 0, 7, -1, 4};
        for (int num : data) {
            standardQueue.add(num);
            myQueue.add(num);
        }

        TaskLogic.solve(myStack, myQueue);
        TaskLogic.solve(standardStack, standardQueue);
    }
}