class Animal{
    private String name;

    public void setAnimal(String name)
    {
        this.name = name;
    }
    public String getAnimal()
    {
        return name;
    }
}

class Cat extends Animal{

        private String cat;
            public void setCat(String cat)
    {
        this.cat= cat;
    }
    public String getCat()
    {
        return cat;
    }

    
}
class Dog extends Cat{
         public void setDog(String Dog)
    {
        this.Dog = Dog;
    }
    public String getDog()
    {
        return Dog;
    }
        private String Dog;
}


public class Encapsulation2 {

    public static void main(String[] args) {
        Dog obj = new Dog();
        obj.setAnimal("Global name is : animal");
        System.out.println(obj.getAnimal());
        obj.setDog("parent name was: Dog");
        System.out.println(obj.getDog());
        obj.setCat("another name was: cat");
        System.out.println(obj.getCat());
    }
}
