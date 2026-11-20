
public class CircularLinkedList {

    Node tail;

    public CircularLinkedList() {
        this.tail = null;
    }

    // insert at tail
    public void InsertAtTail(int data) {
        Node newNode = new Node(data);

        if (this.tail == null) {
            newNode.next = newNode;
            this.tail = newNode;
            return;
        }

        newNode.next = this.tail.next;
        this.tail.next = newNode;
        this.tail = newNode;
    }

    // insert at start
    public void insertAtStart(int data) {
        Node newNode = new Node(data);

        if (this.tail == null) {
            newNode.next = newNode;
            this.tail = newNode;
            return;
        }

        newNode.next = this.tail.next;
        this.tail.next = newNode;
    }

    // print all nodes
    public void printAllNodesData() {
        if (this.tail == null) {
            System.out.println("List is empty");
            return;
        }

        Node currentNode = this.tail.next;

        do {
            System.out.print(currentNode.data + "-->");
            currentNode = currentNode.next;
        } while (currentNode != this.tail.next);

        System.out.println("(back to start)");
    }

    // insert at a given position
    public void insertAtGivenPosition(int data, int target) {
        if (target <= 0) {
            System.out.println("Invalid position");
            return;
        }

        if (target == 1) {
            this.insertAtStart(data);
            return;
        }

        if (this.tail == null) {
            System.out.println("Invalid position");
            return;
        }

        Node currentNode = this.tail.next;
        int currentPosition = 1;

        while (currentPosition < target - 1
                && currentNode != this.tail) {
            currentNode = currentNode.next;
            currentPosition++;
        }

        if (currentPosition != target - 1) {
            System.out.println("Invalid position");
            return;
        }

        Node newNode = new Node(data);

        newNode.next = currentNode.next;
        currentNode.next = newNode;

        if (currentNode == this.tail) {
            this.tail = newNode;
        }

        System.out.println("Inserted at given position");
    }

    // delete at start
    public void deleteAtStart() {
        if (this.tail == null) {
            System.out.println("List is empty");
            return;
        }

        Node head = this.tail.next;

        if (head == this.tail) {
            this.tail = null;
            return;
        }

        this.tail.next = head.next;

        System.out.println("Deleted at start");
    }

    // delete at tail
    public void deleteAtTail() {
        if (this.tail == null) {
            System.out.println("List is empty");
            return;
        }

        Node head = this.tail.next;

        if (head == this.tail) {
            this.tail = null;
            return;
        }

        Node currentNode = head;

        while (currentNode.next != this.tail) {
            currentNode = currentNode.next;
        }

        currentNode.next = this.tail.next;
        this.tail = currentNode;

        System.out.println("Deleted at tail");
    }

    // delete at a given position
    public void deleteAtGivenPosition(int target) {
        if (target <= 0 || this.tail == null) {
            System.out.println("Invalid position");
            return;
        }

        if (target == 1) {
            this.deleteAtStart();
            return;
        }

        Node currentNode = this.tail.next;
        int currentPosition = 1;

        while (currentPosition < target - 1
                && currentNode != this.tail) {
            currentNode = currentNode.next;
            currentPosition++;
        }

        if (currentPosition != target - 1
                || currentNode == this.tail) {
            System.out.println("Invalid position");
            return;
        }

        Node deleteNode = currentNode.next;
        currentNode.next = deleteNode.next;

        if (deleteNode == this.tail) {
            this.tail = currentNode;
        }

        System.out.println("Deleted at given position");
    }

    // search nodes
    public void searchNodesData(int key) {
        if (this.tail == null) {
            System.out.println("List is empty");
            return;
        }

        Node currentNode = this.tail.next;

        do {
            if (currentNode.data == key) {
                System.out.println("Key found");
                return;
            }

            currentNode = currentNode.next;

        } while (currentNode != this.tail.next);

        System.out.println("Key is not found");
    }

    // count nodes containing a given value
    public int countData(int key) {
        int count = 0;

        if (this.tail == null) {
            System.out.println("List is empty");
            return count;
        }

        Node currentNode = this.tail.next;

        do {
            if (currentNode.data == key) {
                count++;
            }

            currentNode = currentNode.next;

        } while (currentNode != this.tail.next);

        System.out.println(count);
        return count;
    }

    // test all operations
    public void testAllOperations() {
        this.InsertAtTail(10);
        this.InsertAtTail(20);
        this.InsertAtTail(30);

        this.printAllNodesData();

        this.insertAtStart(5);
        this.printAllNodesData();

        this.insertAtGivenPosition(15, 3);
        this.printAllNodesData();

        this.deleteAtStart();
        this.printAllNodesData();

        this.deleteAtTail();
        this.printAllNodesData();

        this.searchNodesData(15);
        this.countData(15);

        this.deleteAtGivenPosition(2);
        this.printAllNodesData();
    }
}
