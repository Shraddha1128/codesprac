public class LinearQueueOPerations
{
    int front;
    int rear;
    int capacity;
    int[] arr;
    public LinearQueueOPerations(int capacity)
    {
        this.capacity = capacity;
        front = -1;
        rear = -1;
        this.arr = new int[capacity];
    }
    public void enqueue(int element)
    {
        if( isFull())
        {
            return;
        }
        if(front == -1)
        {
            front = 0;
        }
        rear++;
        arr[rear] = element;
    }
    public int dequeue()
    {
        if(isEmpty())
        {
            return -1;
        }
        if(front == rear)
        {
            front = -1;
            rear = -1;
        }
        int element = arr[front];
        front++;
        return element;
    }
    public boolean isEmpty()
    {
        return front == -1;
    }
    public boolean isFull()
    {
        return rear == capacity -1;
    }
    public void traverse()
    {
        for(int i =front; i<= rear; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
    public static void main(String[] args) {
        
        LinearQueueOPerations linearqueue = new LinearQueueOPerations(5);
        linearqueue.enqueue(10);
        linearqueue.enqueue(20);
        linearqueue.enqueue(30);
        linearqueue.dequeue();
        linearqueue.enqueue(40);
        linearqueue.enqueue(50);
        linearqueue.traverse();
    }
}