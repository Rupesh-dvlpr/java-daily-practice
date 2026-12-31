package hashMap;
/*A store maintains product information using a HashMap, where the product ID is stored as the key and the product quantity is stored as the value.

Write a Java program to accept N product details from the user and store them in a HashMap. Then, accept a product ID that needs to be removed from the map.

Use the remove(Object key) method to remove the corresponding product entry and display the updated map.

Input Format
1. First input: An integer N, representing the number of products.
2. Next N pairs of lines contain:
   - Product ID (Integer)
   - Quantity (Integer)
3. Last input: An integer representing the product ID to be removed.

Output Format
Display the updated HashMap after removing the specified product.*/
import java.util.*;

public class RemoveproductNameFromStoreInventory {
    public static void main(String[] args) {
        Map<Integer,Integer> products = new HashMap<>();
        int num = Integer.parseInt(IO.readln().trim());
        for(int i = 0; i < num ; i++){
            Integer productId = Integer.parseInt(IO.readln().trim());
            Integer quantity = Integer.parseInt(IO.readln().trim());

            products.put(productId, quantity);
        }

        Integer remove = Integer.parseInt(IO.readln().trim());
        products.remove(remove);
        IO.println(products);
    }
}

