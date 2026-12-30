class Node
{
    int data;
    Node next;
    public Node(int data)
    {
        this.data = data;
        next = null;
    }
}
public class LinearQueueUsingLinkedlist {
    
    Node head = null;
    public void enqueue(int element)
    {
        Node newnode = new Node(element);
        if(head == null)
        {
            head =newnode;
            return ;
        }
        Node temp = head;
        while(temp.next != null)
        {
            temp= temp.next;
        }
        temp.next = newnode; 
    }
    public int dequeue()
    {
        if(head == null)
        {
            return -1;
        }
        int element = head.data;
        head = head.next;
        return  element;
    }
    public void traverse()
    {
        Node temp = head;
        while(temp != null)
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        LinearQueueUsingLinkedlist linearqueue = new LinearQueueUsingLinkedlist();
        linearqueue.enqueue(10);
        linearqueue.enqueue(20);
        linearqueue.enqueue(30);
        linearqueue.dequeue();
        linearqueue.enqueue(40);
        linearqueue.enqueue(50);
        linearqueue.traverse();
    }
}
