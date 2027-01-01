
public class CircularLinkedListOp {

    Node head = null;
    Node tail = null;

    public void insertatthebegining(int element)
    {
        Node newNode = new Node(element);

        if(head == null)
        {
            head = newNode;
            tail = newNode;
            newNode.next = head;
            return;
        }

        newNode.next = head;
        head = newNode;
        tail.next = newNode;
    }

    public void insertattheend(int element)
    {
        Node newNode = new Node(element);

        if(head == null)
        {
            head = newNode;
            tail = newNode;
            newNode.next = head;
            return;
        }

        tail.next = newNode;
        tail = newNode;
        tail.next = head;
    }

    public void insertatthespecificposition(int element, int pos)
    {
        if(pos < 1)
        {
            return;
        }

        if(pos == 1)
        {
            insertatthebegining(element);
            return;
        }

        Node temp = head;

        if(head == null)
        {
            return;
        }

        for(int i = 1; i < pos - 1; i++)
        {
            temp = temp.next;

            if(temp == head)
            {
                return;
            }
        }

        Node newNode = new Node(element);
        newNode.next = temp.next;
        temp.next = newNode;

        if(temp == tail)
        {
            tail = newNode;
        }
    }

    public void deleteatthebegining()
    {
        if(head == null)
        {
            return;
        }

        if(head == tail)
        {
            head = null;
            tail = null;
            return;
        }

        head = head.next;
        tail.next = head;
    }

    public void deleteattheend()
    {
        if(head == null)
        {
            return;
        }

        if(head == tail)
        {
            head = null;
            tail = null;
            return;
        }

        Node temp = head;

        while(temp.next != tail)
        {
            temp = temp.next;
        }

        tail = temp;
        tail.next = head;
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

        for(int i = 1; i < pos - 1; i++)
        {
            temp = temp.next;

            if(temp == tail)
            {
                return;
            }
        }

        if(temp.next == head)
        {
            return;
        }

        if(temp.next == tail)
        {
            tail = temp;
        }

        temp.next = temp.next.next;
    }

    public void traverse()
    {
        if(head == null)
        {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;

        do
        {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        while(temp != head);
    }

    public static void main(String[] args) {

        CircularLinkedListOp circularLinkedList = new CircularLinkedListOp();

        circularLinkedList.insertatthebegining(30);
        circularLinkedList.insertatthebegining(20);
        circularLinkedList.insertatthebegining(10);

        circularLinkedList.insertatthespecificposition(35, 3);

        circularLinkedList.insertattheend(40);

        circularLinkedList.insertatthespecificposition(45, 5);

        circularLinkedList.insertattheend(50);

        circularLinkedList.deleteatthebegining();
        circularLinkedList.deleteattheend();
        circularLinkedList.deleteatspecificposition(2);

        circularLinkedList.traverse();
    }
}
