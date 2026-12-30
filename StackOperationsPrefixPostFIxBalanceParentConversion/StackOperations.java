

interface stackADT
{
    public  void pushElement(int element);
    public boolean isEmpty();
    public boolean isFull();
    public int popElement();
    public int peekElement();
    public  void traverseElement();
}
class StackOperations implements  stackADT
{

    int top;
    int capacity;
    int[] arr;
    
    public StackOperations(){}
    public StackOperations(int capacity)
    {
        top = -1;
        this.capacity = capacity;
        this.arr = new int[capacity];
    }
    public int peekElement()
    {
        if(isEmpty())
        {
            return -1;
        }
        return arr[top];
    }
    public  void pushElement(int element)
    {
        if(isFull())
        {
            return;
        }
        top++;
        arr[top] = element;
    }
    public int popElement()
    {
        if(isEmpty())
        {
            return -1;
        }
        int element = arr[top];
        top--;
        return element;
    }
    public  void traverseElement()
    {
        for(int i =top; i >=0; i--)
        {
            System.out.println(arr[i]);
        }
    }
    public boolean isEmpty()
    {
        return top == -1;
    }
    public boolean isFull()
    {
        return top == capacity -1;
    }
    public  static void main(String[] args) {
        
        StackOperations stack = new StackOperations(4);
        stack.pushElement(10);
        stack.pushElement(20);
        stack.pushElement(30);
        stack.popElement();
       
        stack.traverseElement();
         System.out.println(stack.peekElement());
        
    }
}