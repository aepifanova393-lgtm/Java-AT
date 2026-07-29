package StormArea51;

import java.util.LinkedList;

public class AssaultQueue {
    private LinkedList<String> queue;

    public AssaultQueue() {
        queue = new LinkedList<>();
    }

    public void addRecruit(String name) {
        queue.add(name);
        System.out.println("Recruit added to the end of the queue: " + name);
    }

    public String retreatCoward() {
        String name = queue.removeFirst();
        return name;
    }

    public void printQueue() {
        System.out.println(queue);
    }

    @Override
    public String toString() {
        return "Total number of people in the queue: " + queue.size();
    }
}
