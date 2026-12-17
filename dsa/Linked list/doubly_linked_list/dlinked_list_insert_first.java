public class dlinked_list_insert_first{
    private Node head;
    private Node tail;
    private int size;

public dlinked_list_insert_first(){
    this.size=0;
}

public void insertFirst(int val){
    Node node=new Node(val);
    node.next=head;
    node.prev=null;
    if(head!=null){
        head.prev=node;
    }
    head=node;  
    if(tail==null){
        tail=head;
    } 
    size++;
}

     public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }


public class Node{
    private int val;
    private Node next;
    private Node prev;

public Node(int val){
    this.val=val;
}
}
public static void main(String[] args) {
    dlinked_list_insert_first a=new dlinked_list_insert_first();
    a.insertFirst(12);
    a.insertFirst(34);
    a.insertFirst(38);
    a.insertFirst(47);
    a.insertFirst(51);
    a.insertFirst(66);
    a.insertFirst(20);
    a.display();

}
}