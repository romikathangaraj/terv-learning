
interface X {
    int product(int x, int y);
}
abstract class Product implements X {

    public int product(int x, int y) { return x * y; }
}
class Example48 extends Product {
    public static void main(String args[])
    {
        Example48 ob = new Example48();
        int p = ob.product(20, 10);
        System.out.println("Product: " + p);
    }
}