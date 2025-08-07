



class Node{
    int data;
    Node next;
        Node prev;
    
   Node(int data)
    {
        this.data = data;
        this.prev = null;
        this.next = null;
  
    }
}
class SingleLinkedList4{
    Node head;
    public void insertBeginning1(int data)//insert at beginning
    {
        Node newnode = new Node(data);
        if(head!=null)
        {
            newnode.next = head;
            head.prev = newnode;
        }
        head = newnode;
        

    }

    public void addEnd(int data)
    {
        
        Node newnode = new Node(data);
        if(head==null)
        {
            head=newnode;
            return;
        }
        Node temp = head;
        while(temp.next!=null)
        {
            temp=temp.next;
        }
        temp.next = newnode;
        newnode.prev = temp;
    }
    // public void delete()//delete at begining
    // {
        
    //     if(head==null)
    //     {
    //         System.out.println("list is empty");

    //     }
    //     head = head.next;
    // }
    public void delete(){
        if(head == null)
        {
            System.out.println("list is empty");
        }
        Node temp = head;
        while(temp.next!=null)
        {
            temp = temp.next;
        }
        temp.prev.next=null;
    }
    public void display()
    {
        if(head==null)
        {
            System.out.println("list empty");
            return;
        }
        Node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.data+"->");
            temp = temp.next;
        }
        
    }
}

public class DoubleLink {
  
    public static void main(String[] args) {
        SingleLinkedList4 a = new SingleLinkedList4();
        a.insertBeginning1(25);
         a.insertBeginning1(5);
          a.insertBeginning1(26); 
          a.display();
          a.addEnd(100);
          a.addEnd(200);
            a.display();
                  a.delete();
                  a.display();


    }  
}