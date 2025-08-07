class Q{

    int front=0,rear=-1,size=0;
    int capacity;
    int[] queue;
    Q(int capacity)
    {
        this.capacity=capacity;
         queue = new int[capacity];
    }

    void enqueue(int data){
        if(capacity==size-1)
        {
            System.out.println("queue overflow");
        }
        queue[++rear]= data;
        size++;
    }
    int dequeue()
    {
        if(size==0)
        {
            System.out.println("queue underflow");
        }
        int value = queue[front];
        front++;
        size--;
        return value;
    }
    int peek(){
       if(size==0)
       {
        System.out.println("queue is empty");
       }
       return queue[front];
    }
    void display(){
        if(size==0)
        {
            System.out.println("empty");
        }
        for(int i=front;i<=rear;i++)
        {
            System.out.println(queue[i]);
        }
        System.out.println();
    }





}





public class Queue {
public static void main(String[] args) {
    
    Q q = new Q(5);
    q.enqueue(10);
    q.enqueue(20);
    q.enqueue(30);
    q.display();
    System.out.println(q.peek());
    System.out.println(q.dequeue());
    q.display();

}

}
