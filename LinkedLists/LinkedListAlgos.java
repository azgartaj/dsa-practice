package LinkedLists;
public class LinkedListAlgos {
    public static void main(String[] args) {
        int[] initialArr = new int[]{1, 2, 3, 4, 5};

        LinkedList ll = convertArrayToLinkedList(initialArr);
        ll.printList();

        ll.delete(2);
        ll.printList();
        
        ll.insert(1, 2);
        ll.printList();
    }

    static LinkedList convertArrayToLinkedList(int[] arr){
        LinkedList ll = new LinkedList();
        for (int i = 0; i < arr.length; i++){
            ll.append(arr[i]);
        }
        return ll;
    }

}

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

class LinkedList {
    Node root;
    Node last;
    void append(int data){
        if (root == null) {
            root = new Node(data);
            last = root;
            return;
        }
        last.next = new Node(data);
        last = last.next;
    }

    void delete(int data){
        if (root.data == data) {
            root = root.next;
            return;
        }
        Node current = root;
        while(current.next != null && current.next.data != data){
            current = current.next;
        }
        current.next = current.next.next;
    }

    void insert(int pos, int data){
        if (pos == 0){
            Node newRoot = new Node(data);
            newRoot.next = root;
            root = newRoot;
            return;
        }

        Node current = root;
        for (int i = 1; i < pos; i++){
            current = current.next;
        }
        Node anchor = current.next;
        current.next = new Node(data);
        current.next.next = anchor;
    }

    void printList(){
        Node current = root;
        while(current != null){
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}