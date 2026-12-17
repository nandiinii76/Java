public class customqueue1 {
    protected int[] arr;
    private static final int DEFAULT_SIZE = 10;
    int rear = -1;

    public customqueue1() {
        this(DEFAULT_SIZE);
    }

    public customqueue1(int size) {
        this.arr = new int[size];
    }

    public boolean add(int item) {
        if (isFull()) {
            System.out.println("Queue is full");
            return false;
        }
        arr[++rear] = item;
        return true;
    }

    public int remove() throws Exception {
        if (isEmpty()) {
            throw new Exception("Queue is empty");
        }
        int removed = arr[0];
        for (int i = 1; i <=rear; i++) {
            arr[i - 1] = arr[i];
        }
        rear--;
        return removed;
    }

    public int peek() throws Exception {
        if (isEmpty()) {
            throw new Exception("Queue is empty");
        }
        return arr[0];
    }

    public void display(){
        if(isEmpty()){
            System.out.println("Queue is empty");
        return;
        }
        for(int i=0; i<=rear ;i++){
            System.out.print(arr[i]+"<-");
        }
        System.out.println("End");
    }


    public boolean isFull() {
        return rear == arr.length-1;
    }

    public boolean isEmpty() {
        return rear == -1;
    }

      public class Q{
        public static void main(String[] args) {
        CustomQueue q =new CustomQueue(6);
        System.out.println(q.add(22));
        q.add(12);
        q.add(30);
        q.add(56);
        q.add(32);
        q.add(78);
        System.out.println("Removed "+q.remove());
        q.peek();
        }
}
}

