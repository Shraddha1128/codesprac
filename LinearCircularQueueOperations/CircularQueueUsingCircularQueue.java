class Node{
    int data;
    Node next;
    
    public Node(int data)
    {
        this.data =data;
        next = null;
    }
}
public class CircularQueueUsingCircularQueue {

    Node head = null;
    Node tail = null;
    public void enqueue(int element)
    {
        Node newNode = new Node(element);
        if(head == null)
        {
            head= newNode;
            tail = newNode;            
        }
        tail.next = newNode;
        newNode.next = head;
        tail= newNode;
    }
    public int dequeue()
    {
        if(head == null)
        {
            return - 1;
        }
        int element = head.data;
        head = head.next;
        tail.next = head;
        return element;

    }
    public void traverse(){
       Node temp = head;
        do
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }while(temp != head);
    }
 
    public static void main(String[] args) {
        CircularQueueUsingCircularQueue circularqueuet = new CircularQueueUsingCircularQueue();
        circularqueuet.enqueue(10);
        circularqueuet.enqueue(20);
        circularqueuet.enqueue(30);
        circularqueuet.dequeue();
        circularqueuet.enqueue(40);
        circularqueuet.enqueue(50);
        circularqueuet.enqueue(60);
        circularqueuet.traverse();
    }
}
