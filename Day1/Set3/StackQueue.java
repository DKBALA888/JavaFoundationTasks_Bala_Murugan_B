package Day1_Set3;

public class StackQueue {


    static class CustomStack {

        class Node {

            Patient data;
            Node next;

            Node(Patient data) {
                this.data = data;
                this.next = null;
            }
        }

        Node top = null;

        public void push(Patient p) {

            Node newNode = new Node(p);

            newNode.next = top;
            top = newNode;
        }

        public Patient pop() {

            if (top == null) {
                return null;
            }

            Patient p = top.data;

            top = top.next;

            return p;
        }

        public Patient peek() {

            if (top == null) {
                return null;
            }

            return top.data;
        }

        public boolean isEmpty() {

            return top == null;
        }
    }


    static class CustomQueue {

        class Node {

            Patient data;
            Node next;

            Node(Patient data) {
                this.data = data;
                this.next = null;
            }
        }

        Node front = null;
        Node rear = null;

        int count = 0;

        public void enqueue(Patient p) {

            Node newNode = new Node(p);

            if (rear == null) {

                front = newNode;
                rear = newNode;

            } else {

                rear.next = newNode;
                rear = newNode;
            }

            count++;
        }

        public Patient dequeue() {

            if (front == null) {
                return null;
            }

            Patient p = front.data;

            front = front.next;

            if (front == null) {
                rear = null;
            }

            count--;

            return p;
        }

        public Patient peek() {

            if (front == null) {
                return null;
            }

            return front.data;
        }

        public boolean isEmpty() {

            return front == null;
        }
    }

    public static void main(String[] args) {

        Patient[] patients = HospitalData.patients;


        System.out.println("===== WALK-IN TOKEN QUEUE =====");

        CustomQueue queue = new CustomQueue();

        for (Patient p : patients) {

            queue.enqueue(p);
        }

        System.out.println("Total Tokens: " + queue.count);

        Patient first = queue.dequeue();

        Patient second = queue.dequeue();

        System.out.println("Patient Served: " + first.name);

        System.out.println("Patient Served: " + second.name);

        System.out.println("Next Patient: " + queue.peek().name);

        System.out.println("Remaining Tokens: " + queue.count);



        System.out.println("\n===== RECENT PATIENTS STACK =====");

        CustomStack stack = new CustomStack();

        stack.push(patients[0]);

        System.out.println("Viewed: " + patients[0].name);

        stack.push(patients[1]);

        System.out.println("Viewed: " + patients[1].name);

        stack.push(patients[2]);

        System.out.println("Viewed: " + patients[2].name);

        System.out.println("Most Recently Viewed: " +
                           stack.peek().name);

        System.out.println("Removed from History: " +
                           stack.pop().name);

        System.out.println("Previous Patient Viewed: " +
                           stack.peek().name);



        System.out.println("\n===== COMPARISON =====");

        System.out.println("Queue Principle: FIFO");

        System.out.println("Stack Principle: LIFO");

        System.out.println("Queue Enqueue: O(1)");

        System.out.println("Queue Dequeue: O(1)");

        System.out.println("Stack Push: O(1)");

        System.out.println("Stack Pop: O(1)");

        System.out.println("Peek: O(1) for both");

        System.out.println("Space Complexity: O(n) for both");
    }
}
Output:
===== WALK-IN TOKEN QUEUE =====
Total Tokens: 30
Patient Served: Arun
Patient Served: Bala
Next Patient: Kumar
Remaining Tokens: 28

===== RECENT PATIENTS STACK =====
Viewed: Arun
Viewed: Bala
Viewed: Kumar
Most Recently Viewed: Kumar
Removed from History: Kumar
Previous Patient Viewed: Bala

===== COMPARISON =====
Queue Principle: FIFO
Stack Principle: LIFO
Queue Enqueue: O(1)
Queue Dequeue: O(1)
Stack Push: O(1)
Stack Pop: O(1)
Peek: O(1) for both
Space Complexity: O(n) for both
