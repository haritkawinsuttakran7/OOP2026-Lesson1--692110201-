// Task 6 (Part B - Lesson 2)
public class Main {
    // TODO: write the main method.
    public static void main (String[] args) {
        //  1. Create the book with a constructor: Java Basics by Suda, 2024, isbn 978-0001
        Book book = new Book("978-0001", "Java Basics", "Suda", 2024);
        //  2. Create shop "Campus Store" and add 3 products (use constructors, no dot assignment):
        //       P001 Notebook 59.5, stock 20
        //       P002 Pen      15.0, stock 50
        //       P003 Bag     250.0, stock 2
        Shop shop = new Shop("Campus Store");
        Product p1 = new Product("P001", "Notebook", 59.5, 20, "General");
        Product p2 = new Product("P002", "Pen", 15.0, 50, "General");
        Product p3 = new Product("P003", "Bag", 250.0, 2, "General");
        //  3. Print the book's printInfo(), then P001's printInfo(), then the shop's printSummary()
        shop.addProduct(p1);
        shop.addProduct(p2);
        shop.addProduct(p3);

        book.printInfo();
        p1.printInfo();
        shop.printSummary();



    }

}
