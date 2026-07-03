public class SearchTest {

    public static void main(String[] args) {

        Product[] products = {

                new Product(103, "Laptop", "Electronics"),
                new Product(101, "Shoes", "Fashion"),
                new Product(105, "Watch", "Accessories"),
                new Product(102, "Phone", "Electronics"),
                new Product(104, "Bag", "Fashion")

        };

        System.out.println("===== Linear Search =====");

        Product p1 = Search.linearSearch(products, 102);

        if (p1 != null)
            System.out.println(p1);
        else
            System.out.println("Product not found.");

        System.out.println();

        System.out.println("===== Binary Search =====");

        Product p2 = Search.binarySearch(products, 102);

        if (p2 != null)
            System.out.println(p2);
        else
            System.out.println("Product not found.");
    }
}