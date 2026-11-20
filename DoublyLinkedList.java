
public class DoublyLinkedList {

    Node head;

    public DoublyLinkedList() {
        this.head = null;
        System.out.println("Doubly linked list object created");
    }

    // insert at start
    public void InsertAtBeginning(int data) {
        Node newNode = new Node(data);

        if (this.head != null) {
            newNode.next = this.head;
            this.head.prev = newNode;
        }

        this.head = newNode;
        System.out.println("inserted at start");
    }

    // insert at end
    public void InsertAtEnd(int data) {
        Node newNode = new Node(data);

        if (this.head == null) {
            this.head = newNode;
            System.out.println("list was empty, made new node head");
            return;
        }

        Node currentNode = this.head;

        while (currentNode.next != null) {
            currentNode = currentNode.next;
        }

        currentNode.next = newNode;
        newNode.prev = currentNode;

        System.out.println("inserted at end");
    }

    // print all nodes from beginning
    public void PintAllNodesData() {
        if (this.head == null) {
            System.out.println("List is empty");
            return;
        }

        System.out.println("Nodes in the list");

        Node currentNode = this.head;

        while (currentNode != null) {
            System.out.print(currentNode.data + "<-->");
            currentNode = currentNode.next;
        }

        System.out.println("NULL");
    }

    // insert at a given position
    public void insertAtGivenPosition(int data, int target) {
        if (target <= 0) {
            System.out.println("invalid position");
            return;
        }

        if (target == 1) {
            this.InsertAtBeginning(data);
            return;
        }

        Node currentNode = this.head;
        int currentPosition = 1;

        while (currentPosition < target - 1) {
            if (currentNode == null) {
                break;
            }

            currentNode = currentNode.next;
            currentPosition = currentPosition + 1;
        }

        if (currentNode == null) {
            System.out.println("invalid position");
            return;
        }

        Node newNode = new Node(data);

        newNode.next = currentNode.next;
        newNode.prev = currentNode;

        if (currentNode.next != null) {
            currentNode.next.prev = newNode;
        }

        currentNode.next = newNode;

        System.out.println("inserted at given position");
    }

    // delete at beginning
    public void deleteAtBeginning() {
        if (this.head == null) {
            System.out.println("List is empty");
            return;
        }

        if (this.head.next == null) {
            this.head = null;
            System.out.println("deleted");
            return;
        }

        this.head = this.head.next;
        this.head.prev = null;

        System.out.println("deleted at beginning");
    }

    // delete at end
    public void deletAtEnd() {
        if (this.head == null) {
            System.out.println("List is empty");
            return;
        }

        if (this.head.next == null) {
            this.head = null;
            System.out.println("deleted");
            return;
        }

        Node currentNode = this.head;

        while (currentNode.next.next != null) {
            currentNode = currentNode.next;
        }

        currentNode.next = null;

        System.out.println("deleted at end");
    }

    // delete at a given position
    public void deleteAtGivenPosition(int target) {
        if (target <= 0 || this.head == null) {
            System.out.println("invalid position");
            return;
        }

        if (target == 1) {
            this.deleteAtBeginning();
            return;
        }

        Node currentNode = this.head;
        int currentPosition = 1;

        while (currentPosition < target) {
            currentNode = currentNode.next;

            if (currentNode == null) {
                System.out.println("invalid position");
                return;
            }

            currentPosition++;
        }

        currentNode.prev.next = currentNode.next;

        if (currentNode.next != null) {
            currentNode.next.prev = currentNode.prev;
        }

        System.out.println("deleted at given position");
    }

    // search nodes
    public void searchNodesData(int key) {
        if (this.head == null) {
            System.out.println("List is empty");
            return;
        }

        Node currentNode = this.head;

        while (currentNode != null) {
            if (currentNode.data == key) {
                System.out.println("key found");
                return;
            }

            currentNode = currentNode.next;
        }

        System.out.println("key is not found");
    }

    // count nodes containing a given value
    public int countData(int key) {
        int count = 0;

        if (this.head == null) {
            System.out.println("List is empty");
            return count;
        }

        Node currentNode = this.head;

        while (currentNode != null) {
            if (currentNode.data == key) {
                count++;
            }

            currentNode = currentNode.next;
        }

        System.out.println(count);
        return count;
    }

    // print all nodes from end
    public void printReverse() {
        if (this.head == null) {
            System.out.println("List is empty");
            return;
        }

        Node currentNode = this.head;

        while (currentNode.next != null) {
            currentNode = currentNode.next;
        }

        while (currentNode != null) {
            System.out.print(currentNode.data + "<-->");
            currentNode = currentNode.prev;
        }

        System.out.println("NULL");
    }

    // test all operations
    public void testAllOperations() {
        this.InsertAtBeginning(1);
        this.InsertAtBeginning(2);
        this.InsertAtBeginning(3);
        this.InsertAtEnd(4);

        this.PintAllNodesData();
        this.printReverse();

        this.insertAtGivenPosition(10, 2);
        this.PintAllNodesData();

        this.deleteAtBeginning();
        this.PintAllNodesData();

        this.deletAtEnd();
        this.PintAllNodesData();

        this.searchNodesData(2);
        this.countData(2);
    }
}
