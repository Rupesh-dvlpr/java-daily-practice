package CollectionComparator;
/*Develop a Java program using the Comparable interface to sort product objects based on their prices in ascending order (low to high).

Requirements
1. BLC Class: Product

- Implement the Comparable<Product> interface.

Attributes:
- String productName
- int price

Constructor:
- public Product(String productName, int price) – Initialize product details.

Methods:
- public int compareTo(Product other) – Compare products based on price in ascending order.

- public void display() – Display product name and price.

2. Main Class: ProductMain
- Read the number of products (N) using Scanner.
- Create an ArrayList<Product>.
- Read N product names and prices dynamically.
- Create and add each product object to the ArrayList.
- Sort products using Collections.sort().
- Display all products using an enhanced for loop and the display() method.
*/
import java.util.*;

public class ComparableDemo2 {
    public static void main(String[] args) {
        int num = Integer.parseInt(IO.readln());
        ArrayList<Product> prod = new ArrayList<>();

        for(int i=0; i<num; i++){
            String name = IO.readln();
            int price = Integer.parseInt(IO.readln());
            prod.add(new Product(name, price));
        }
        
        Collections.sort(prod);
        for(Product p : prod){
            p.display();
        }
        
    }
}

class Product implements Comparable<Product>{
    String productName;
    int price;

    public Product(String productName, int price){
        this.productName = productName;
        this.price = price;
    }

    public int compareTo(Product other){
        return Integer.compare(this.price, other.price);
    }

    public void display(){
        System.out.println("Product Name: "+productName+", Price: "+price);
    }
}

