



 class Copyconstructor {
    String name;
    int id;

    Copyconstructor( String name,int id) {
        this.name = name;
        this.id = id;
    }

    public Copyconstructor(Copyconstructor obj2) {

        this.name = obj2.name;
        this.id = obj2.id;
    }
    

}
 

public class Geeks{
    public static void main(String[] args) {
        Copyconstructor bc = new Copyconstructor("romi",12);
        Copyconstructor bc1 = new Copyconstructor(bc);
        System.out.println(bc1.name);
        System.out.println(bc1.id);
      
    }
}
