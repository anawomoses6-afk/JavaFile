import java.util.ArrayList;
import java.util.List;

public class Queue {

    private List<Integer> elements;

    public Queue() {
        elements = new ArrayList<>();
    }

    public void enqueue(int item) {
        elements.add(item);
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        return elements.remove(0);
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        return elements.get(0);
    }


    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public int size() {
        return elements.size();
    }
}