package Day1_Set2;

import java.util.Stack;
import java.util.Queue;
import java.util.ArrayDeque;

public class ReviewAdjustment {

    // Custom Stack

    static class CustomStack {

        class Node {

            double amount;
            Node next;

            Node(double amount) {
                this.amount = amount;
                this.next = null;
            }
        }

        Node top = null;

        public void push(double amount) {

            Node newNode = new Node(amount);

            newNode.next = top;
            top = newNode;
        }

        public double pop() {

            if (top == null) {
                throw new IllegalStateException("Stack is empty");
            }

            double amount = top.amount;

            top = top.next;

            return amount;
        }

        public boolean isEmpty() {
            return top == null;
        }
    }

    static class CustomQueue {

        class Node {

            Transaction data;
            Node next;

            Node(Transaction data) {
                this.data = data;
                this.next = null;
            }
        }

        Node front = null;
        Node rear = null;

        int count = 0;

        public void enqueue(Transaction data) {

            Node newNode = new Node(data);

            if (rear == null) {

                front = newNode;
                rear = newNode;

            } else {

                rear.next = newNode;
                rear = newNode;
            }

            count++;
        }

        public Transaction dequeue() {

            if (front == null) {
                return null;
            }

            Transaction data = front.data;

            front = front.next;

            if (front == null) {
                rear = null;
            }

            count--;

            return data;
        }

        public boolean isEmpty() {
            return front == null;
        }
    }

    public static void main(String[] args) {

        Transaction[] transactions = BankData.transactions;

        Transaction t = transactions[0];

        double original = t.amount;


        System.out.println("===== CUSTOM STACK =====");

        CustomStack customStack = new CustomStack();

        System.out.println("Original Amount: " + t.amount);

        customStack.push(t.amount);

        t.amount = 800;

        System.out.println("Adjusted Amount: " + t.amount);

        customStack.push(t.amount);

        t.amount = 1200;

        System.out.println("Adjusted Amount: " + t.amount);

        while (!customStack.isEmpty()) {

            t.amount = customStack.pop();

            System.out.println("Reversed Amount: " + t.amount);
        }

        double customFinal = t.amount;


        System.out.println("\n===== BUILT-IN STACK =====");

        Stack<Double> stack = new Stack<>();

        t.amount = original;

        System.out.println("Original Amount: " + t.amount);

        stack.push(t.amount);

        t.amount = 800;

        System.out.println("Adjusted Amount: " + t.amount);

        stack.push(t.amount);

        t.amount = 1200;

        System.out.println("Adjusted Amount: " + t.amount);

        while (!stack.isEmpty()) {

            t.amount = stack.pop();

            System.out.println("Reversed Amount: " + t.amount);
        }

        double builtInFinal = t.amount;


        System.out.println("\n===== CUSTOM QUEUE =====");

        CustomQueue customQueue = new CustomQueue();

        for (Transaction transaction : transactions) {

            customQueue.enqueue(transaction);
        }

        System.out.println("Pending Reviews: " +
                           customQueue.count);

        Transaction c1 = customQueue.dequeue();

        Transaction c2 = customQueue.dequeue();

        System.out.println("Reviewed Transaction: " +
                           c1.transactionId);

        System.out.println("Reviewed Transaction: " +
                           c2.transactionId);

        System.out.println("Remaining Reviews: " +
                           customQueue.count);


        System.out.println("\n===== BUILT-IN QUEUE =====");

        Queue<Transaction> queue = new ArrayDeque<>();

        for (Transaction transaction : transactions) {

            queue.offer(transaction);
        }

        System.out.println("Pending Reviews: " + queue.size());

        Transaction b1 = queue.poll();

        Transaction b2 = queue.poll();

        System.out.println("Reviewed Transaction: " +
                           b1.transactionId);

        System.out.println("Reviewed Transaction: " +
                           b2.transactionId);

        System.out.println("Remaining Reviews: " + queue.size());


        System.out.println("\n===== COMPARISON =====");

        System.out.println("Stack Results Match: " +
                           (customFinal == builtInFinal));

        System.out.println("Queue Results Match: " +
                (c1.transactionId == b1.transactionId &&
                 c2.transactionId == b2.transactionId &&
                 customQueue.count == queue.size()));

        System.out.println("Custom Stack and Queue: O(1)");

        System.out.println("Built-in Insertion: O(1) amortized");

        System.out.println("Built-in Removal: O(1)");

        System.out.println("Space Complexity: O(n)");
    }
}
Output:

===== CUSTOM STACK =====
Original Amount: 500.0
Adjusted Amount: 800.0
Adjusted Amount: 1200.0
Reversed Amount: 800.0
Reversed Amount: 500.0

===== BUILT-IN STACK =====
Original Amount: 500.0
Adjusted Amount: 800.0
Adjusted Amount: 1200.0
Reversed Amount: 800.0
Reversed Amount: 500.0

===== CUSTOM QUEUE =====
Pending Reviews: 30
Reviewed Transaction: 1001
Reviewed Transaction: 1002
Remaining Reviews: 28

===== BUILT-IN QUEUE =====
Pending Reviews: 30
Reviewed Transaction: 1001
Reviewed Transaction: 1002
Remaining Reviews: 28

===== COMPARISON =====
Stack Results Match: true
Queue Results Match: true
Custom Stack and Queue: O(1)
Built-in Insertion: O(1) amortized
Built-in Removal: O(1)
Space Complexity: O(n)
