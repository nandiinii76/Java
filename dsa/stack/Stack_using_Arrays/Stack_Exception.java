public class Stack_Exception {
    protected int[] arr;
    private static final int default_size=10;  
    int ptr=-1;
    
    public Stack_Exception(){
        this(default_size);
    }

    public Stack_Exception(int size){
        this.arr=new int[size];
    }

    public boolean push(int item){
        if(isFull()){
            System.out.println("Stack is full");
            return false;
        }
        ptr++;
        arr[ptr]=item;
        return true;
    }
    private boolean isFull(){
        return ptr==arr.length-1;
    }

    public int pop() throws StackException{
        if(isEmpty()){
            throw new StackException("Stack is empty");
        }
        int removed=arr[ptr];
        ptr--;
        return removed;
    
    }
    private boolean isEmpty(){
        return ptr==-1;
    }

    public int peek() throws StackException{
        if(isEmpty()){
            throw new StackException("Stack is empty to display top element");
        }
        int a=arr[ptr];
        return a;
    }
    public class StackException extends Exception{
        public StackException(String message){
            super(message);
        }
    }
    public static class S{
    public static void main(String[] args) throws StackException {
        CustomStack stack=new CustomStack(6);
        stack.push(22);
        stack.push(12);
        stack.push(35);
        stack.push(56);
        stack.push(32);
        stack.push(8);

        System.out.println(stack.peek());

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.peek());
    }
}
}




