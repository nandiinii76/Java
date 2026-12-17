public class CustomStack {
    protected int[] data;
    private static final int default_value=10;
    int ptr=-1;

    public CustomStack(){
        this(default_value);
    }

    public CustomStack(int size){
        this.data=new int[size];
    }
    public boolean push(int item){
        if(isFull()){
            System.out.println("Stack is full");
            return false;
        }
        ptr++;
        data[ptr]=item;
        return true;
    }
    public int pop() {
        if(isEmpty()){
            System.out.println("Stack is empty");
            return ptr;
        }
        int removed=data[ptr];
        ptr--;
        return removed;
    }
    public int peek() {
        if(isEmpty()){
           System.out.println("Stack is empty");
           return ptr;
        }
        return data[ptr];
    }
    public int size(){
        return ptr+1;
    }
    public void display(){
        for(int i=ptr;i>=0;i--){
            System.out.println(data[i]);
        }
    }
    public void clear(){
        ptr=-1;
    }
    public int getMin(){
        if(isEmpty()){
            System.out.println("Stack is empty");
            return ptr;
        }
        int min=data[ptr];
        for(int i=ptr;i>=0;i--){
            if(data[i]<min){
                min=data[i];
            }
        }
        return min;
    }
    public boolean isFull(){
        return ptr==data.length-1;
    }
    public boolean isEmpty(){
        return ptr==-1;
    }
    public static void main(String[] args) {
        CustomStack stack=new CustomStack(6);
        stack.push(20);
        stack.push(40);
        stack.push(60);
        stack.push(80);
        stack.push(100);
        stack.push(120);
        stack.push(140);
        stack.display();
        System.out.println(stack.size());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

    }
}