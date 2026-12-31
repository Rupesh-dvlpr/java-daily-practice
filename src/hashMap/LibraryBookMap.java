package hashMap;

import java.util.HashMap;
import java.util.Map;

/*A library system stores book IDs as keys and book titles as values. Add books to the map. If a book ID already exists, update its title.
Hint : use put(K key, V value)
(Inserts or updates the value for the given key)
Input:

put(101, "Java Basics")
put(102, "Data Structures")
put(101, "Advanced Java")


Output:

{101=Advanced Java, 102=Data Structures}*/
public class LibraryBookMap {
	
	    public static void main(String[] args) {
	        Map<Integer,String> books = new HashMap<>();
	        int num = Integer.parseInt(IO.readln().trim());
	        for(int i=0; i<num; i++){
	            Integer id = Integer.parseInt(IO.readln().trim());
	            String title = IO.readln();
	            books.put(id, title);
	        }
	        IO.println("Library Book Map: "+books);
	        
	    
	}

}
