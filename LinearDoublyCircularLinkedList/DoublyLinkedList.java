class Node
{
    int data;
    Node prev;
    Node next;
    public Node(int data)
    {
        this.data = data;
        prev = null;
        next = null;
    }
}
public class DoublyLinkedList {

    Node head = null;
    Node tail = null;
    public void insertatthebegining(int element)
    {
        Node newNode = new Node(element);
        if(head == null)
        {
            head = newNode;
            tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    public void insertaththeend(int element)
    {
        Node newNode = new Node(element);
        if(head == null)
        {
            head = newNode;
            tail = newNode;
            return;
        }
        // tail.next = newNode;
        // tail = newNode;
        Node temp = head;
        while(temp.next != null)
        {
            temp = temp.next;
        }
        newNode.prev = temp;        
        temp.next = newNode;
        newNode.next =null;  
        tail = newNode;      
    }
    public void insertatspecificposition(int element, int pos)
{
    if(head == null || pos == 1)
    {
        insertatthebegining(element);
        return;
    }

    Node temp = head;
    Node newNode = new Node(element);

    for(int i = 1; i < pos - 1 && temp.next != null; i++)
    {
        temp = temp.next;
    }

    newNode.next = temp.next;
    newNode.prev = temp;

    if(temp.next != null)
    {
        temp.next.prev = newNode;
    }

    temp.next = newNode;

    if(newNode.next == null)
    {
        tail = newNode;
    }
}
    public void deleteatthebegining()
    {
        if(head == null)
        {
            return ;
        }         
        head = head.next;
        head.prev = null;
    }
    public void deleteattheend()
    {
        if(head == null)
        {
            return;
        } 

       Node temp = head;
        while(temp.next.next != null)
        {
            temp = temp.next;
        }
        temp.next.prev = null;
        temp.next = null;
        tail = temp;
        // tail=tail.prev;
        // tail.next = null;   
    }
    public void deleteatspecificposition(int pos)
{
    if(head == null || pos < 1)
    {
        return;
    }

    if(pos == 1)
    {
        deleteatthebegining();
        return;
    }

    Node temp = head;

    for(int i = 1; i < pos && temp != null; i++)
    {
        temp = temp.next;
    }

    if(temp == null)
    {
        return;
    }

    if(temp == tail)
    {
        deleteattheend();
        return;
    }

    temp.prev.next = temp.next;
    temp.next.prev = temp.prev;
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
        
        DoublyLinkedList doublylist = new DoublyLinkedList();
        doublylist.insertatthebegining(30);
        doublylist.insertatthebegining(20);
        doublylist.insertatthebegining(10);
        doublylist.insertaththeend(40);
         doublylist.insertatspecificposition(25, 3);
        //  doublylist.deleteatthebegining();
        //  doublylist.deleteattheend();
        doublylist.deleteatspecificposition(3);
        doublylist.traverse();

    }
}
