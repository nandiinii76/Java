public class circular_linked_list_insert {
    private Node head;
    private Node tail;
    int size;
 
    public circular_linked_list_insert(){
        this.size=0;
    }

public void insertFirst(int val){
    Node node=new Node(val);
    if(head==null){
        head=node;
        tail=node;
        node.next=node;
        return;
    }
    tail.next=node;
    node.next=head;
    tail=node;

}

     public void display() {
        Node temp = head;
        if(head!=null){
            do { 
                System.out.print(temp.val+" -> ");
                temp=temp.next;
            } 
            while(temp!=head);
            System.out.println("Head");
    }
}


public class Node{
    int val;
    Node next;

public Node(int val){
    this.val=val;
}
}

public static void main(String[] args) {
    circular_linked_list_insert a=new circular_linked_list_insert();
    a.insertFirst(20);
    a.insertFirst(40);
    a.insertFirst(60);
    a.insertFirst(80);
    a.insertFirst(100);
    a.insertFirst(120);
    a.insertFirst(140);
    a.display();
    
}
}