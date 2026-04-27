public class Main {
    public static void main(String[] args) {

        CutieQueue cutieQueue = new CutieQueue(3);

        // Enqueue some cuties
        cutieQueue.enqueue(new Cat("Mochi"));
        cutieQueue.enqueue(new Puppy("Biscuit"));
        cutieQueue.enqueue(new Cat("Noodle"));

        // Try to enqueue onto a full queue
        cutieQueue.enqueue(new Puppy("Dumpling"));

        System.out.println("Queue size: " + cutieQueue.size()); // 3

        // Dequeue all cuties (should come out in FIFO order)
        cutieQueue.dequeue();
        cutieQueue.dequeue();
        cutieQueue.dequeue();

        // Try to dequeue from empty queue
        cutieQueue.dequeue();

        System.out.println("Queue size: " + cutieQueue.size()); // 0
    }
}