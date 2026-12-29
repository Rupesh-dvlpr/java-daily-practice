package CollectionComparator;
/*Develop a Java program using the Comparator interface to sort products by price in ascending order. If two products have the same price, sort them alphabetically by product name.

Requirements:
1. BLC Class: Product

Attributes:
- String productName
- int price

Constructor:
- public Product(String productName, int price) – Initialize product details.

Methods:
- public String getProductName() – Return the product name.
- public int getPrice() – Return the product price.
- public void display() – Display product name and price.

2. Main Class: ProductMain
- Read the number of products (N) using Scanner.
- Create an ArrayList<Product>.
- Read N product names and prices dynamically.
- Create and add each product object to the ArrayList.
- Create a Comparator<Product> to compare products:
  - First, compare prices in ascending order.
  - If prices are equal, compare product names alphabetically.
- Use Collections.sort() with the Comparator.
- Display all sorted products using an enhanced for loop and the display() method.*/
import java.util.*;

public class ComparatorDemo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.nextLine();
        ArrayList<Productp> prod = new ArrayList<>();
        for(int i = 0 ; i < num; i++){
            String productName = sc.nextLine();
            int price = sc.nextInt();
            sc.nextLine();
            prod.add(new Productp(productName,price));
        }
        
        Comparator<Productp> compare = (p1,p2)->{
            int result = Integer.compare(p1.getPrice(),p2.getPrice());
            if(result == 0){
                return p1.getProductName().compareToIgnoreCase(p2.getProductName());
            }
            return result;
        };

        Collections.sort(prod, compare);

        for(Productp p : prod){
            p.display();
        }
    }
}

class Productp{
    String productName;
    int price;

    public Productp(String productName, int price){
        this.price = price;
        this.productName = productName;
    }

    public String getProductName(){
        return productName;
    }

    public int getPrice(){
        return price;
    }

    public void display(){
        IO.println("Product Name: "+productName+", Price: "+price);
    }
}
