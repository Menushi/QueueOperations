public class QueueOperations {

    static class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    static class Queue {
        Node front, rear;

        void enqueue(String value) {
            Node newNode = new Node(value);

            if (rear == null) {
                front = rear = newNode;
                return;
            }

            rear.next = newNode;
            rear = newNode;
        }

        void dequeue() {
            if (front == null) {
                System.out.println("Queue is empty");
                return;
            }

            front = front.next;

            if (front == null) {
                rear = null;
            }
        }

        void display() {
            Node temp = front;
            System.out.print("Queue: [");

            while (temp != null) {
                System.out.print(temp.data);
                if (temp.next != null) {
                    System.out.print(", ");
                }
                temp = temp.next;
            }
            System.out.println("]");
        }
    }

    public static void main(String[] args) {

        Queue queue = new Queue();
        
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        System.out.println("After inserting A, B, C:");
        queue.display();

        queue.dequeue();
        System.out.println("After deleting one element:");
        queue.display();

        queue.enqueue("D");
        queue.enqueue("E");
        System.out.println("After inserting D, E:");
        queue.display();

        queue.dequeue();
        queue.dequeue();
        System.out.println("After deleting two elements:");
        queue.display();

        queue.enqueue("F");
        System.out.println("After inserting F:");
        queue.display();
    }
}

