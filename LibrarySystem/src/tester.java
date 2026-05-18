public class tester  {
    public static void main(String[] args) {
        Book b1=new Book("harry potter","j.k rowling",99.99,325);
        Book b2= new Book("the hobbit","j.r.r tolkien",89.50,300);
        b1.printDetails();
        System.out.println();
        b2.printDetails();
        System.out.println();
        b1.setPrice(50.5);
        b1.printDetails();
        System.out.println();
        b2.setPrice(80.2);
        b2.printDetails();
    }
}
