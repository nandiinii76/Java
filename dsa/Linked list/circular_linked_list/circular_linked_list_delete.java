public class circular_linked_list_delete {
    private Node head;
    private Node tail;
    int size;
 
    public circular_linked_list_delete(){
        this.size=0;
    }

public void insert(int val){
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

public void delete(int val){
    Node node=head;
    if(node==null){
        return;
    }
    if(node.val==val){
        head=head.next;
        tail.next=tail;
        return;
    }
    do {
        Node temp=node.next;
        if(temp.val==val){
            node.next=temp.next;
            break;
        }
        node=node.next;  
    } while(node!=head);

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
    circular_linked_list_delete a=new circular_linked_list_delete();
    a.insert(20);
    a.insert(40);
    a.insert(60);
    a.insert(80);
    a.insert(100);
    a.insert(120);
    a.insert(140);
    a.display();
    a.delete(80);
    a.display();
    
}
}
