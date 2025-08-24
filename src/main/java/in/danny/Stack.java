package in.danny;

public class Stack {
    int stackSize;
    int top;
    int[] stackArray;

    public Stack(int stackSize) {
        this.stackSize = stackSize;
        top = -1;
        stackArray = new int[stackSize];
    }

    public void push(int value) {
        if (top == stackSize - 1) {
            expand();
        }
        stackArray[++top] = value;

    }
    public int pop() {
        if(top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        if(size() <= stackSize/4) {
           shrink();
        }
        return stackArray[top--];
    }

    private void shrink() {
        int[] newStackArray = new int[stackSize / 2];
        System.arraycopy(stackArray, 0, newStackArray, 0, size());
        stackArray = newStackArray;
        stackSize = stackArray.length;
    }

    private void expand() {
        int[] newStackArray = new int[stackSize * 2];
        System.arraycopy(stackArray, 0, newStackArray, 0, size());
        stackArray = newStackArray;
        stackSize = stackArray.length;
    }
    public int size() {
        return top + 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void printStack() {
        for (int i = top; i >= 0; i--) {
            System.out.print(stackArray[i] + " ");
        }
    }
}
