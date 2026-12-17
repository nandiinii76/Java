public class dlinked_list_delete_between {
    private Node head;
    private Node tail;
    private int size;

public dlinked_list_delete_between(){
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

 public void insertLast(int val){
        Node node=new Node(val);
        if(tail==null){
            head=node;
            tail=node;
        }
        else{
           tail.next=node;
        node.prev=tail;
        tail=node; 
        }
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
    for (int i = 1; i < index; i++) {
        temp=temp.next;
    }
    Node node=new Node(val);
    node.next=temp.next;
    temp.next.prev=node;
    node.prev=temp;
    temp.next=node;
    size++;
}

public int deleteFirst(){
    int val=head.val;
    head=head.next;
    if(head==null){
        head=null;
        tail=null;
    }
    size--;
    return val;
}

public int deleteLast(){
    int val=tail.val;
    tail=tail.prev;
    if(tail!=null){
        tail.next=null;
    }
    size--;
    return val;
}

public int deletBetween(int index){
    if(index==0){
        return deleteFirst();
    }
    if(index==size-1){
        return deleteLast();
    }
     Node temp = head;

    for (int i = 0; i < index; i++) {
        temp = temp.next;
    }
    int val = temp.val;
    temp.prev.next = temp.next;
    temp.next.prev = temp.prev;
    size--;
    return val;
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
    dlinked_list_delete_between a=new dlinked_list_delete_between();
    a.insertFirst(12);
    a.insertFirst(34);
    a.insertFirst(38);
    a.insertFirst(47);
    a.insertFirst(51);
    a.insertFirst(66);
    a.insertFirst(20);
    a.display();
    a.insertLast(10);
    a.display();
    a.insertBetween(2,3);
    a.display();
    int s=a.deleteFirst();
    System.out.println(s);
    a.display();
    int q=a.deleteLast();
    System.out.println(q);
    a.display();
    a.deletBetween(4);
    a.display();

}
}


