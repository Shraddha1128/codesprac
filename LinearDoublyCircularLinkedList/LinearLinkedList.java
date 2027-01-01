class Node
{
    int data;
    Node next;
    public Node(int data)
    {
        this.data =data;
        next = null;
    }
}
public class LinearLinkedList
{
    Node head = null;
    public void insertatthebegining(int element)
    {
        Node newNode = new Node(element);
        if(head == null)
        {
            head = newNode;
            return ;
        }
        newNode.next = head;
        head = newNode;
    }
    public void insertattheend(int element)
    {
        Node newnNode = new Node(element);
        if(head== null)
        {
            head = newnNode;
            return ;
        }
        Node temp = head;
        while(temp.next != null)
        {
            temp = temp.next;
        }
        temp.next = newnNode;
    }
    public void insertatthespecificposition(int element, int index)
    {
        Node newNode = new Node(element);
        Node temp = head;
        for(int i =0; i < index - 1 && temp.next != null; i++)
        {
            temp = temp.next;
        }
        temp.next = newNode;
    }
    public void deleteatthebegining()
    {
        if(head == null)
        {
            return;
        }
        head = head.next;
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
            temp=temp.next;
        }
        temp.next =null;
    }
    public void deleteatspecificposition(int pos)
    {
        Node temp = head;
        for(int i =0; i < pos-1 && temp.next != null; i++)
        {
            temp = temp.next;
        }
        temp.next = temp.next.next;
    }
    public boolean search(int element)
    {
        Node temp = head;
        while(temp != null)
        {
            if(temp.data == element)
            {
                return true;
            }
            temp = temp.next;
        }
        return  false;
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
        
        LinearLinkedList linearlinkedlist = new LinearLinkedList();
        linearlinkedlist.insertatthebegining(30);
        linearlinkedlist.insertatthebegining(20);
        linearlinkedlist.insertatthebegining(10);
        linearlinkedlist.insertatthespecificposition(35,3);
        linearlinkedlist.insertattheend(40);
        linearlinkedlist.insertatthespecificposition(45,5);
        linearlinkedlist.insertattheend(50);
        linearlinkedlist.deleteatthebegining();
        linearlinkedlist.deleteattheend();
        linearlinkedlist.deleteatspecificposition(2);
        linearlinkedlist.traverse();
        System.out.println("\nElement : "+ (linearlinkedlist.search(38) ? "Found" : "Not Found"));
    }
}