public class linked_list_delete_first{
    private Node head;
    private Node tail;
    private int size;

    public linked_list_delete_first() {
        this.size = 0;
    }

    public void insertFirst(int val) {
        Node node = new Node(val);
        node.next = head;
        head = node;

        if (tail == null) {
            tail = head;
        }
        size++;
    }

    public void insertLast(int val){
        if(tail==null){
            insertFirst(val);
            return;
        }
        Node node = new Node(val);
            tail.next=node;
            tail=node;
            size++;
        }
    
    public void insertBetween(int val,int index){
        if(index==0){
            insertFirst(val);
            return;
        }
        if(index==size){
            insertLast(val);
            return;
        }
        Node temp=head;
        for (int i = 1; i < index; i++){
            temp=temp.next;
        }
        Node node =new Node(val);
        node.next=temp.next;
        temp.next=node;
        size++;
    }

    public int deleteFirst(){
        int value=head.value;
        head=head.next;
        if(head==null){
            tail=null;
        }
        size--;
        return value;

    }


    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    private class Node {
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {

        linked_list_delete_first list = new linked_list_delete_first();
        list.insertFirst(100);
        list.insertFirst(200);
        list.insertFirst(300);
        list.insertFirst(400);
        list.display();
        list.insertLast(500);
        list.display();
        list.insertBetween(350,3);
        list.display();
        int a=list.deleteFirst();
        System.out.println(a);
        list.display();
    }  
}

