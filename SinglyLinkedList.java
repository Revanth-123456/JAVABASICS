public class SinglyLinkedList {

    Node head;

    public SinglyLinkedList() {
        this.head = null;
        System.out.println("Singly linked list object created");
    }

    // insert at start
    // it doesnot matter whether there are any nodes or not
    public void InsertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = this.head;
        this.head = newNode;
        System.out.println("inserted at start");
    }

    // insert at end
    public void InsertAtEnd(int data) {
        // if there is no nodes

        Node newNode = new Node(data);

        if (this.head == null) {
            this.head = newNode;
            System.out.println("list was empty,made new node has head");
            return;
        }

        Node currentNode = this.head;
        while (currentNode.next != null) {
            currentNode = currentNode.next;
        }
        currentNode.next = newNode;
        System.out.println("inserted at end");
    }

    // print all nodes
    public void PintAllNodesData() {
        if (this.head == null) {
            System.out.println("List is empty");
            return;
        }

        System.out.println("Node in the list");

        Node currentNode = this.head;
        while (currentNode != null) {
            System.out.print("" + currentNode.data + "-->");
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
            System.out.println("invalid");
            return;
        }
        Node newNode = new Node(data);
        newNode.next = currentNode.next;
        currentNode.next = newNode;
    }

    // delete at beginning
    public void deleteAtBeginning() {
        if (this.head == null) {
            System.out.println("NOT ");
            return;
        }
        if (this.head.next == null) {
            this.head = this.head.next;
            return;
        }

        this.head = this.head.next;
        System.out.println("deleted");
    }

    // delete at end
    public void deletAtEnd() {
        if (this.head == null) {
            System.out.println("NOT ");
            return;
        }
        if (this.head.next == null) {
            this.head = this.head.next;
            return;
        }

        Node currentNode = this.head;
        while (currentNode.next.next != null) {
            currentNode = currentNode.next;
        }
        currentNode.next = null;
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

    // count nodes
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

    public void insertAtPosition() {
        this.insertAtGivenPosition(1, -1);
        this.insertAtGivenPosition(1, 0);

        this.InsertAtBeginning(1);
        this.PintAllNodesData();
        this.insertAtGivenPosition(2, 1);
        this.PintAllNodesData();
        this.insertAtGivenPosition(3, 3);
        this.PintAllNodesData();
        this.insertAtGivenPosition(10, 10);
        this.PintAllNodesData();
        this.insertAtGivenPosition(8, 1);

        this.deleteAtBeginning();
        this.deletAtEnd();

        this.PintAllNodesData();

        this.searchNodesData(2);
        this.insertAtGivenPosition(2, 1);

        this.PintAllNodesData();

        this.countData(2);
    }

    public void testAllOperations() {
        this.InsertAtBeginning(1);
        this.InsertAtBeginning(2);
        this.InsertAtBeginning(3);
        this.InsertAtEnd(4);
        this.PintAllNodesData();

    }
}
