package com.nit.linkedListPrograms;

import java.util.*;

public class SmartTaskManager {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        LinkedList<String> list = new LinkedList<>();

        for (int i = 1; i <= n; i++) {
            list.add(sc.next());
        }

        String first = sc.next();
        String last = sc.next();

        addFirst(list, first);
        addLast(list, last);

        System.out.println("Tasks after adding: " + list);

        System.out.println("Next task: " + getFirst(list));

        pollFirst(list);

        System.out.println("Final tasks: " + list);
    }

    public static void addFirst(LinkedList<String> list, String task) {
        list.addFirst(task);
    }

    public static void addLast(LinkedList<String> list, String task) {
        list.addLast(task);
    }

    public static String getFirst(LinkedList<String> list) {
        if (list.isEmpty()) {
            return "No tasks available";
        }
        return list.getFirst();
    }

    public static void pollFirst(LinkedList<String> list) {
        if (!list.isEmpty()) {
            System.out.println("Processed task: " + list.pollFirst());
        } else {
            System.out.println("No tasks to process");
        }
    }
}
