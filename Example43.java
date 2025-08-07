public class Example43 {
    String name;
    int rollno;
    float marks;

    public Example43(String name,int rollno, float marks) {
        this.name = name;
        this.rollno = rollno;
        this.marks = marks;
    }
    public String getName(){
        return name;
    }
    public int getRollno(){
        return rollno;
    }
    public float getMarks(){
        return marks;
    }
    @Override public String toString()
    {
        return("the name is "+name+"the roll no is"+rollno+"the marks is"+marks);
    }

    
    public static void main(String[] args) {
    Example43 a = new Example43("romika", 12, 14.0f);
    System.out.println(a.toString());
}

}
