
public class Queue {
    public Queue(int size) {
        values = new Double[size];
        front = 0;
        rear = -1;
        counter = 0;
    }
    public boolean isEmpty() {
        return (counter == 0);
    }
    public boolean isFull() {
        return (counter == values.length);
    }
    public Double enqueue(double value) {
        if (isFull()) {
            System.out.println("Queue is full");
            return null;
        }
        rear = (rear + 1) % values.length;//to handle the case when rear is at the end of the array
        values[rear] = value;//add the value to the rear of the queue
        counter++;
        return value;//returning the value enqueued
    }
    public Double dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return null;//if queue is empty, return null
        }
        double value = values[front];// get the value at the front of the queue
        front = (front + 1) % values.length;//to handle the case when front is at the end of the array
        counter--;//decrement the counter
        return value;//return the value dequeued
    }
    public void displayQueue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;//if queue is empty, return
        }
        for (int i = front; i!= rear; i = (i + 1) % values.length) {
            System.out.print(values[i] + " ");//print all the values in the queue
        }
        System.out.println(values[rear]);//print the last value in the queue
    }
    private Double[] values;//array to store the values of the queue
    private int front;//index of the front of the queue
    private int rear;//index of the rear of the queue
    private int counter;//counter to keep track of the number of elements in the queue

    public static void main(String[] args) {
        Queue myQueue = new Queue(4);
        System.out.println(myQueue.isEmpty());
        myQueue.enqueue(-2);
        myQueue.enqueue(3);
        myQueue.enqueue(1);
        System.out.println("The queue has 3 items: -2, 3, 1");
        myQueue.displayQueue();
        myQueue.enqueue(8);
        myQueue.enqueue(6);
        System.out.println("The queue has 4 items: -2, 3, 1, 8");
        System.out.println(myQueue.isFull());
        myQueue.displayQueue();
        myQueue.dequeue();
        myQueue.dequeue();
        System.out.println("The queue has 2 items: 1, 8");
        myQueue.displayQueue();
        myQueue.dequeue();
        myQueue.dequeue();
        myQueue.dequeue();
        System.out.println("The queue is empty:");
        myQueue.displayQueue();

    }
}