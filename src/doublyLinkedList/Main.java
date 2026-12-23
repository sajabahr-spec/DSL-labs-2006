package doublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> dlist=new DoublyLinkedList<Integer>();
        dlist.addFirst(1);
        dlist.addFirst(2);
        dlist.addFirst(3);
        dlist.addFirst(4);
        dlist.addFirst(5);
        dlist.removeFirst();
        dlist.removeLast();
        System.out.println(dlist.getFirst());
        System.out.println(dlist.getLast());
        dlist.display();
    }
}
