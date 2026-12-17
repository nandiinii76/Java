public class CustomQueue {
    protected int[] arr;
    private static final int default_size=10;  
    int rear=-1;
    int front=0;
    
    public CustomQueue(){
        this(default_size);
    }

    public CustomQueue(int size){
        this.arr=new int[size];
    }

    public boolean add(int item){
        if(isFull()){
            System.out.println("Queue is full");
            return false;
        }
        rear++;
        arr[rear]=item;
        return true;
    }
    private boolean isFull(){
        return rear==arr.length-1;
    }

    public int remove(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front++];
    
    }
    private boolean isEmpty(){
        return front>rear;
    }

    public int peek(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;

        }
        int a=arr[front];
        return a;
    }
    public class Q{
        public static void main(String[] args) {
        CustomQueue queue =new CustomQueue(6);
        queue.add(22);
        queue.add(12);
        queue.add(35);
        queue.add(56);
        queue.add(32);
        queue.add(78);

        System.out.println(queue.peek());

        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        
    }
}
}


