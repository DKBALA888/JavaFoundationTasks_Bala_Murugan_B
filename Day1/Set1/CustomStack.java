package Day1_Set1;

public class CustomStack {

    class StackNode {

        Order order;
        double oldAmount;
        StackNode next;

        StackNode(Order order, double oldAmount) {
            this.order = order;
            this.oldAmount = oldAmount;
            this.next = null;
        }
    }

    StackNode top = null;

    public void push(Order order, double oldAmount) {

        StackNode newNode = new StackNode(order, oldAmount);

        newNode.next = top;
        top = newNode;
    }

    public void pop() {

        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }

        top.order.amount = top.oldAmount;

        System.out.println("Undo successful");
        top.order.display();

        top = top.next;
    }

    public void peek() {

        if (top == null) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Previous Amount: " 
                               + top.oldAmount);
        }
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void edit(Order order, double newAmount) {

        push(order, order.amount);

        order.amount = newAmount;

        System.out.println("Order Edited:");
        order.display();
    }

    public static void main(String[] args) {

        CustomStack stack = new CustomStack();

        Order order = RetailOrderDesk.orders[0];

        System.out.println("Original Order:");
        order.display();

        stack.edit(order, 800);
        stack.edit(order, 1200);

        stack.pop();
        stack.pop();
    }
}

Output:

Order Edited:
1001 C101 1200.0 2026-12-17 09:10:05
Undo successful
1001 C101 800.0 2026-12-17 09:10:05
Undo successful
1001 C101 500.0 2026-12-17 09:10:05
