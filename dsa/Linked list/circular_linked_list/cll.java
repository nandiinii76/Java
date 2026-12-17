public class cll {
    private Node head;
    private Node tail;
    private class Node {
        int val;
        Node next;

        public Node(int val) {
            this.val=val;
        }
    }
    public void insertFirst(int val) {
        Node node=new Node(val);
        if (head==null) {
            head=node;
            tail=node;
            node.next=head; 
            return;
        }
        node.next=head;
        head=node;
        tail.next = head; 
    }
    public void insertLast(int val) {
        Node node = new Node(val);

        if (head == null) {
            insertFirst(val);
            return;
        }

        tail.next = node;
        node.next = head;
        tail = node;
    }
    public void delete(int val) {
        if (head == null)
            return;
        if (head.val==val) {
            head=head.next;
            tail.next=head;
            return;
        }
        Node temp = head;
        do {
            Node nextNode = temp.next;
            if (nextNode.val==val) {
                temp.next=nextNode.next;
                if (nextNode==tail) {
                    tail=temp;
                }
                break;
            }
            temp = temp.next;
        } while (temp != head);
    }
    public void display() {
        if (head==null) 
            return;
        Node temp=head;
        do {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(back to head)");
    }
    public static void main(String[] args) {
        cll list = new cll();
        list.insertFirst(10);
        list.insertFirst(20);
        list.insertLast(30);
        list.insertLast(40);
        list.display();
        list.delete(20);
        list.display();
    }
}