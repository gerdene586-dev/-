import java.util.Scanner;
import java.util.ArrayList;

public class MyStack {
    private ArrayList<Object> elements;

    public MyStack() {
        elements = new ArrayList<>();
    }

    public void push(Object item) {
        elements.add(item);
    }

    public Object pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Стек хоосон байна.");
        }
        return elements.remove(elements.size() - 1);
    }

    public Object peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Стек хоосон байна.");
        }
        return elements.get(elements.size() - 1);
    }

    public int size() {
        return elements.size();
    }

    public boolean isEmpty() {
        return elements.isEmpty();
    }

    public void inputStack(Scanner sc) {
        sc.nextLine();
        System.out.print("Элементүүдийг зайгаар тусгаарлан оруулна уу (жишээ: 8 9 89 98): ");
        String input = sc.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("Элемент оруулаагүй байна.");
            return;
        }

        String[] values = input.split("\\s+");
        for (String value : values) {
            push(value);
        }
        System.out.println(values.length
                + " элемент нэмэгдлээ. Эхний утга стек рүү хамгийн түрүүнд орсон.");
    }

    public void printStack() {
        System.out.print("Стек (Оройгоос доош): [ ");
        for (int i = elements.size() - 1; i >= 0; i--) {
            System.out.print(elements.get(i).toString() + " ");
        }
        System.out.println("]");
    }

    public MyStack[] splitStack() {
        MyStack stack1 = new MyStack();
        MyStack stack2 = new MyStack();
        
        int mid = elements.size() / 2;
        for (int i = 0; i < elements.size(); i++) {
            if (i < mid) {
                stack1.push(elements.get(i));
            } else {
                stack2.push(elements.get(i));
            }
        }
        return new MyStack[] { stack1, stack2 };
    }

    public MyStack combineStack(MyStack otherStack) {
        MyStack result = new MyStack();
        
        for (int i = 0; i < this.elements.size(); i++) {
            result.push(this.elements.get(i));
        }
        
        for (int i = 0; i < otherStack.elements.size(); i++) {
            result.push(otherStack.elements.get(i));
        }
        
        return result;
    }
}