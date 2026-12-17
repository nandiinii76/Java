public class linked_list {
    private Node head;
    private Node tail;
    private int size;

    public linked_list() {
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

    public int deleteLast(){
        if(size<=1){
            return deleteFirst();
           
        }
        Node second_last=get(size-2);
        int val=tail.value;
        tail=second_last;
        tail.next=null;
        size--;
        return val;
    }
    public Node get(int index){
        Node node=head;
        for (int i = 0; i <index; i++) {
            node=node.next;
            
        }
        return node;
    }

    public int deleteBetween(int index){
        if(index==0){
            return deleteFirst();
        }
        if(index==size-1){
            return deleteLast();
        }
        Node prev=get(index-1);
        int val=prev.next.value;
        prev.next=prev.next.next;
        size--;
        return val;
    }


    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    public Node search(int value){
        Node node=head;
        while(node!=null){
            if(node.value==value){
                return node;
            }
            node=node.next;
        }
        return null;
    }

    private class Node {
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static void main(String[] args) {

        linked_list list = new linked_list();
        list.insertFirst(100);
        list.insertFirst(200);
        list.insertFirst(300);
        list.insertFirst(400);
        list.insertFirst(500);
        list.insertFirst(700);
        list.display();
        list.insertLast(900);
        list.display();
        list.insertBetween(350,3);
        list.display();
        int a=list.deleteFirst();
        System.out.println(a);
        list.display();
        System.out.println(list.deleteLast());
        list.display();
        System.out.println(list.deleteBetween(2));
        list.display();
        list.search(200);
        list.display();
    }  
}



