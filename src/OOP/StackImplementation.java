package OOP;

/*
 * Decompiled with CFR 0.152.
 */
public class StackImplementation {
    int[] arr = new int[5];
    int top = -1;

    void push(int x) {
        if (this.top == 4) {
            System.out.print("STACK OVERFLOW");
        }
        this.arr[++this.top] = x;
    }

    void pop() {
        if (this.top == -1) {
            System.out.println("STACK UNDERFLOW");
        }
        --this.top;
    }

    void display() {
        int i = this.top;
        while (i >= 0) {
            System.out.print(this.arr[i] + " ");
            --i;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        StackImplementation s = new StackImplementation();
        s.push(10);
        s.push(18);
        s.push(100);
        s.pop();
        s.display();
    }
}


