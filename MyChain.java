public class MyChain {
    private Node head;
    private int size;

    public MyChain() {
        head = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void add(Object theElement) {
        Node newNode = new Node(theElement);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public Object removeFirst() {
        if (head == null) {
            throw new IllegalStateException("Жагсаалт хоосон байна.");
        }

        Object element = head.element;
        head = head.next;
        size--;
        return element;
    }

    public boolean contains(Object element) {
        Node current = head;
        while (current != null) {
            if (current.element.equals(element)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public Object[] toArray() {
        Object[] arr = new Object[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.element;
            current = current.next;
        }
        return arr;
    }

    public void addRange(Object[] elements) {
        if (elements == null) return;
        for (Object obj : elements) {
            this.add(obj);
        }
    }

    public MyChain union(MyChain chain) {
        MyChain result = new MyChain();
        
        Node current = this.head;
        while (current != null) {
            result.add(current.element);
            current = current.next;
        }
        
        if (chain != null) {
            Node cNode = chain.head;
            while (cNode != null) {
                if (!result.contains(cNode.element)) {
                    result.add(cNode.element);
                }
                cNode = cNode.next;
            }
        }
        return result;
    }

    public MyChain intersection(MyChain chain) {
        MyChain result = new MyChain();
        if (chain == null) return result;

        Node current = this.head;
        while (current != null) {
            if (chain.contains(current.element)) {
                if (!result.contains(current.element)) {
                    result.add(current.element);
                }
            }
            current = current.next;
        }
        return result;
    }

    public void display() {
        Node current = head;
        System.out.print("Жагсаалт: [ ");
        while (current != null) {
            System.out.print(current.element + " ");
            current = current.next;
        }
        System.out.println("]");
    }
}