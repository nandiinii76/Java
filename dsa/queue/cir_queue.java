public class cir_queue{
     protected int[] arr;
    private static final int DEFAULT_SIZE = 10;
    int rear = 0;
    int front=0;
    int size=0;

    public cir_queue() {
        this(DEFAULT_SIZE);
    }

    public cir_queue(int size) {
        this.arr = new int[size];
    }

     public boolean isFull() {
        return size == arr.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean insert(int item){
        if(isEmpty()){
            return false;
        }
        arr[rear++]= item;
        rear=rear%arr.length;
        size++;
        return true;
    }

    public int remove() throws Exception{
        if(isEmpty()){
            throw new Exception("Queue is empty");
        }
        int removed= arr[front++];
        front=front%arr.length;
        size--;
        return removed;
    }

    public int front() throws Exception{
        if (isEmpty()) {
            throw new Exception("Queue is empty");
        }
        return arr[front];
    }

    public void display(){
        for(int i=front; i<rear;i++){
            System.out.println(arr[i]+"<-");
        }
        System.out.println("End");
    }

     public class Q{
        public static void main(String[] args) {
        cir_queue queue =new cir_queue(6);
        queue.insert(20);
        queue.insert(12);
        queue.insert(35);
        queue.insert(56);
        queue.insert(32);
        queue.insert(78);
        queue.display();
        System.out.println(queue.remove());
        queue.display();


    }
}

}