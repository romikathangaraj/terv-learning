
    interface Parent{
        void show();
    }
    interface Parent1{
        void display();
    }
    class Child implements Parent,Parent1{
        public void show()
        {
            System.out.println("parent class");
        }
        public void display(){
            System.out.println("parent class found");
        }
    public static void main(String[] args) {
        Child obj = new Child();
        obj.show();
        obj.display();
    }
    
}
