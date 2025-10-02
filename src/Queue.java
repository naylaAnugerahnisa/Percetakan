class Queue {
    Node front;
    Node rear;

    void enqueue(File file) {
        Node newNode = new Node(file);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Dequeue (menghapus elemen dari depan queue)
    public File dequeue() {
        if (this.front == null) {
            System.out.println("Queue is empty, no one to serve.");
            return null;
        }
        Node temp = this.front;
        this.front = this.front.next;

        if (this.front == null) {
            this.rear = null;
        }

        return temp.file;
    }

    void display() {
        if (front == null) {
            System.out.println("Print queue is empty.");
        } else {
            Node current = front;
            while (current != null) {
                System.out.println(current.file);
                current = current.next;
            }
        }
    }

     // Mengecek apakah queue kosong
     public boolean isEmpty() {
        return front == null;
    }
}