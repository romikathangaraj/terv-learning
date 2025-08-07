public class Exam31 {
    public static void main(String[] args) {
        StringBuilder a = new StringBuilder("Hello");
        System.out.println(a.append("world"));
        System.out.println(a.delete(0,5));
      System.out.print(String.valueOf(a.charAt(0)).toUpperCase());
      System.out.println(a.substring(1));

    }
}
