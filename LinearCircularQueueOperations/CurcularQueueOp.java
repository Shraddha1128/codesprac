
public class CurcularQueueOp {
    int front ;
    int rear;
    int capacity;
    int[] arr;
    public CurcularQueueOp(int capacity)
    {
        front = -1;
        rear = -1;
        this.capacity = capacity;
        this.arr = new int[capacity];
    }
    public void enqueue(int element)
    {
        if(isFull())
        {
            return ;
        }
        if(front == -1)
        {
            front = 0;
        }
        rear = (rear+1)%capacity;
        arr[rear] = element;
    }
    public boolean isFull()
    {
        return front == (rear+1)%capacity;
    }
    public boolean isEmty()
    {
        return front == -1;
    }
    public int dequeue()
    {
        if(isEmty())
        {
            return -1;
        }
        int element = arr[front];
        if(front == rear)
        {
            front =-1;
            rear=-1;
        }
        else
        {
            front = (front+1)%capacity;
        }       
        return element;
    }
    public void traverse()
    {
        if(isEmty())
        {
            return ;
        }
        int i =front;
        while(true)
        {
            System.out.println(arr[i]);
            if(i == rear)
            {
                break;
            }
            i = (i+1)%capacity;
        }
    }
    public static void main(String[] args) {
        
         CurcularQueueOp circularqueue = new CurcularQueueOp(5);
        circularqueue.enqueue(10);
        circularqueue.enqueue(20);
        circularqueue.enqueue(30);
        circularqueue.dequeue();
        circularqueue.enqueue(40);
        circularqueue.enqueue(50);
        circularqueue.enqueue(60);
        circularqueue.traverse();
    }
}
