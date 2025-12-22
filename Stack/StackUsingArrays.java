package Stack;

import java.util.Scanner;

class StackUsingArrays
{
    public static void main(String[] args)
    {
        Stack st = new Stack();

        st.create();

        st.push(10);
        st.push(2);
        st.print();
        st.push(99);
        int popped = st.pop();
        System.out.println(popped);
        st.print();
        st.push(1);
        int peeked = st.peek();
        System.out.println(peeked);
        st.print();
        st.push(100);
        st.print();

    }
}

class Stack
{

    int n;
    int[] stack;
    int top = -1;

    void create()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter stack size: ");
        n = sc.nextInt(); //As we're implementing stack using array, so we take size of array, to also prevent underflow
        stack = new int[n]; //stack is empty
    }


    void push(int val)
    {
        //For pushing value into the stack, we Check for OverFlow Condition first
        if (top == n - 1) {
            System.out.println("Stack is full.");
            return;
        }

        stack[++top] = val;
    }


    int pop()
    {
        //For popping value from the stack, we check for Underflow condition
        if (top == -1) {
            System.out.println("Stack is empty.");
            return -1;
        }

        return stack[top--];
    }


    int peek()
    {
        //For peeking value also, we should check for underflow condition
        if (top == -1) {
            System.out.println("Stack is empty.");
            return -1;
        }
        return stack[top];
    }


    int size()
    {
        return top + 1;
    }

    void print() {
        //For printing stack also, we should check for underflow condition

        if (top == -1)
        {
            System.out.println("Stack is empty.");
            return;
        }

        System.out.print("Stack: ");
        for (int i = 0; i <= top; i++)  //i will run until equals to top as top will be pointing to last index of the array cum stack
        {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }

}