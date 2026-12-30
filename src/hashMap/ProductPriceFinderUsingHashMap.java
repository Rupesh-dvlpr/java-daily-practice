package hashMap;
/*Develop a Java application to store product names with their prices and retrieve the price of a requested product using HashMap.

Requirements:
Class: ProductPrice

Variable:
Map<String, Double> prices = new HashMap<>();

Methods:
1. void addProduct(String name, double price)
   - Store product information using put().

2. double findPrice(String name)
   - Retrieve the product price using get().
   - Return -1.0 if the product is unavailable.

Main Method:
1. Create a Scanner object.
2. Read the number of products.
3. Read each product name and price.
4. Call addProduct() to store product information.
5. Read the product name to search.
6. Call findPrice() and display the returned price.
7. Format the output to remove unnecessary trailing decimal zeros.

Note:
A Map stores key-value pairs and is not a subtype of the Collection interface.*/
import java.util.*;

public class ProductPriceFinderUsingHashMap {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int num = sc.nextInt();
       sc.nextLine();
       Productprice product = new Productprice();
       for(int i = 0; i < num; i++){
        String name = sc.nextLine();
        double price = sc.nextDouble();
        sc.nextLine();
        product.addProduct(name,price);
       }
        String target = sc.nextLine();
        IO.println((int)product.findPrice(target));
    }
}
class Productprice{
    Map<String, Double> prices = new HashMap<>();

    public void addProduct(String name, double price){
        prices.put(name, price);
    }

    public double findPrice(String name){
        if(prices.containsKey(name))
        return prices.get(name);
        else
        return -1.0;
    }
}
