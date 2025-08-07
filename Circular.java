class ListNode {
    int data;
    ListNode prev;
    ListNode next;

    ListNode(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

class CircularLinkedList {
    ListNode head;
    ListNode tail;

    public void insertFirst(int data) {
        ListNode newnode = new ListNode(data);
        if (head == null) {
            head = tail = newnode;
            head.prev = head.next = head;
        } else {
            newnode.next = head;
            newnode.prev = tail;
            head.prev = newnode;
            tail.next = newnode;
            head = newnode;
        }
    }

    public void delete() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        } else if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = tail;
            tail.next = head;
        }
    }

    public void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        ListNode temp = head;
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(back to head)");
    }
}




public class Circular {
    public static void main(String[] args) {
  
    
    CircularLinkedList a = new CircularLinkedList();
    a.insertFirst(10);
     a.insertFirst(20);
      a.insertFirst(30);
     a.display();
     a.delete();
     a.display();

    
}
}
