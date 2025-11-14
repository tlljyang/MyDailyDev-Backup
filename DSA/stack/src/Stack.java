public class Stack {
    private Double[] values;
    private int top;

    // Constructor to initialize the stack with given size
    public Stack(int size) {
        values = new Double[size];
        top = -1;
    }

    // Check if the stack is empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Push a value onto the stack
    public Double push(double value) {
        if (!isFull()) {
            values[++top] = Double.valueOf(value);
            return top();
        }
        return null;
    }

    // Display all elements in the stack
    public void displayStack() {
        System.out.print("top -->");
        for(int i =top; i >= 0; i --)
            System.out.println("\t|\t " +
                    String.format("%, .4f",values[i].doubleValue()) +
                    "\t|");
        System.out.println("\t+-----------------------+");
    }

    // Get the top element of the stack
    public Double top() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return null;// Return null if stack is empty
        }
        return values[top];
    }

    // Check if the stack is full
    public boolean isFull() {
        return top == values.length - 1;//  0 based index, so the last index is values.length - 1   
    }

    // Pop the top element from the stack
    public Double pop() {
        if (isEmpty()) {
            return null;// Return null if stack is empty 
        }
        return values[top--];// Decrement the top pointer and return the popped value
    }

    public static void main(String[] args) {
        Stack myStack = new Stack(4);
        System.out.println(myStack.isEmpty());
        
        myStack.push(-3);
        myStack.push(5);
        System.out.println("The stack has 2 items:");
        myStack.displayStack();
        
        myStack.push(1);
        myStack.push(2);
        myStack.push(-1); // This will be ignored since stack is full
        System.out.println("The stack has 4 items:");
        myStack.displayStack();
        
        System.out.println("The top is: " + myStack.top());
        System.out.println(myStack.isFull());
        
        myStack.pop();
        myStack.pop();
        myStack.pop();
        myStack.pop();
        System.out.println("The stack is empty:");
        myStack.displayStack();
    }
}