package hashSet;
/*Create a product code program using HashSet. Read product codes dynamically and check whether each code is already present before adding it. The addCode() method should return true if the code is new and successfully added, or false if the code already exists.

Requirements:
BLC Class Name: ProductCodes
Attributes:
codes: Set<Integer>

Constructor:
Implement a parameterized constructor to initialize codes.

Methods:
1)Method Name: addCode()
Parameter: int code
Return Type: boolean
Access Modifier: public
Description: Check whether the code already exists using contains(). If it exists, return false. Otherwise, add the code and return true.

Main Class Name: ProductCodesMain
Main Method:
1. Create a HashSet<Integer>.
2. Create a ProductCodes object.
3. Read the number of product codes dynamically.
4. Read product codes dynamically.
5. Call addCode() for each code.
6. Display the return value for each operation.
*/
import java.util.*;

public class CheckHashSetDuplicatesUsingContains {
    public static void main(String[] args) {
        HashSet<Integer> codes = new HashSet<>();
        ProductCodes pcode = new ProductCodes(codes);
        int num = Integer.parseInt(IO.readln());
       if(num > 0){
         for(int i = 0; i < num; i++){
            int code = Integer.parseInt(IO.readln());
            boolean result = pcode.addCode(code);
            IO.println("Code "+code+" added: "+result);
        }
       }else{
        IO.println("Invalid number of product codes");
       }
        
    }
}

class ProductCodes{
    Set<Integer> codes;

    ProductCodes(Set<Integer> codes){
        this.codes = codes;
    }

    public boolean addCode(int code){
        if(codes.contains(code)){
            return false;
        }else{
        codes.add(code);
        return true;
        }
    }


}