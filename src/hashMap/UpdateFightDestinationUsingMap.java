package hashMap;

import java.util.*;

public class UpdateFightDestinationUsingMap {
    public static void main(String[] args) {
        Map<String, String> flights = new HashMap<>();
        int num = Integer.parseInt(IO.readln().trim());
        for(int i = 0; i<num; i++){
            
            String id = IO.readln();
            String destination = IO.readln();
            flights.put(id, destination);
        }
        IO.println("Flight Destination Map: "+flights);
    }
}
