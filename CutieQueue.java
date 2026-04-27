import java.util.ArrayList;

public class CutieQueue {

    private ArrayList<Cutie> queue;
    private int maxSize;

    public CutieQueue(int maxSize) {
        this.maxSize = maxSize;
        this.queue = new ArrayList<>(maxSize);
    }

    // Add a Cutie to the back of the queue
    public void enqueue(Cutie cutie) {
        if (queue.size() == maxSize) {
            System.out.println("Queue is full! Cannot enqueue: " + cutie.description());
            return;
        }
        queue.add(cutie);
        System.out.println("Enqueued: " + cutie.description() + " (Cuteness: " + cutie.cutenessRating() + "/10)");
    }

    // Remove and return the Cutie at the front of the queue
    public Cutie dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty! Nothing to dequeue.");
            return null;
        }
        Cutie removed = queue.remove(0); // removes from front (FIFO)
        System.out.println("Dequeued: " + removed.description());
        return removed;
    }

    // Return current number of elements in the queue
    public int size() {
        return queue.size();
    }

    // Helper: check if queue is empty
    public boolean isEmpty() {
        return queue.size() == 0;
    }
}