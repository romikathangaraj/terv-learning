public class Outer {

    // Static nested clas

    public static void main(String[] args) {
        // Call static method without creating any object
        staticClass a = new staticClass();
        a.display();
    }
}
   class StaticClass {
        public static void display() {
            System.out.println("Hello from the static class!");
        }
    }

