public class DSA_Application {
    public static void main(String[] args) {
        SinglyLinkedList singlyLinkedList = new SinglyLinkedList();
        // singlyLinkedList.testAllOperations();
        singlyLinkedList.insertAtPosition();

        DoublyLinkedList dl = new DoublyLinkedList();
        dl.testAllOperations();

        CircularLinkedList cl = new CircularLinkedList();
        cl.testAllOperations();
    }

}
