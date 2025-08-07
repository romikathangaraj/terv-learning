class Node{
    int data;
    Node next;
   Node(int data)
    {
        this.data = data;
        this.next = null;
    }
}
class SingleLinkedList{
    Node head;
    public void insertBeginning(int data)//insert at beginning
    {
        Node newnode = new Node(data);
        newnode.next = head;
        head = newnode;

    }
    public void delete()//delete at begining
    {
        
        if(head==null)
        {
            System.out.println("list is empty");

        }
        head = head.next;
    }
    public void display()
    {
        if(head==null)
        {
            System.out.println("list empty");
        }
        Node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        
    }
}

public class Main4{
    public static void main(String[] args) {
        SingleLinkedList a = new SingleLinkedList();
        a.insertBeginning(25);
         a.insertBeginning(5);
          a.insertBeginning(26);
          a.delete();
          a.display();


    }
}