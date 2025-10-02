class LinkedList {
    Node head;

    void add(File file) {
        Node newNode = new Node(file);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    void display() {
        if (head == null) {
            System.out.println("No files available.");
        } else {
            Node current = head;
            while (current != null) {
                System.out.println(current.file);
                current = current.next;
            }
        }
    }
}
