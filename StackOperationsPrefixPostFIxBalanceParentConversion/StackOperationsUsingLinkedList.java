class Node
{
    int data;
    Node next;
    int top;
    public Node(int data)
    {
        this.data = data;
        next = null;
    }
}
public class StackOperationsUsingLinkedList {

    Node head = null;
    public void push(int element)
    {
        Node newNode = new Node(element);
        if(isEmpty())
        {
            head = newNode;
            return ;
        }
        newNode.next = head;
        head = newNode;
    }
    public int pop()
    {
        if(isEmpty())
        {
            return -1;
        }
        int element = head.data;
        head = head.next;
        return element;
    }
    public void traverse()
    {
        Node temp = head;
        while(temp != null)
        {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
    public  int peek()
    {
        return head.data;
    }
    public boolean isEmpty()
    {
        return head == null;
    }
    public static void main(String[] args) {
        
        StackOperationsUsingLinkedList stack = new StackOperationsUsingLinkedList();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.pop();
        stack.push(40);
        stack.traverse();
    }
}
