package hashSet;
/*Create an employee program where two different Employee objects return the same hash code. Store them in a HashSet and demonstrate that both objects can still be stored when equals() considers them different. Read employee IDs and names dynamically and display the HashSet size.

Requirements:
BLC Class Name: Employee
Attributes:
employeeId: int
employeeName: String

Constructor:
Implement a parameterized constructor to initialize employeeId and employeeName.

Methods:
1)Method Name: hashCode()
Parameter: No parameter
Return Type: int
Access Modifier: public
Description: Return the same hash code for every Employee object to create a hash collision.

2)Method Name: equals()
Parameter: Object obj
Return Type: boolean
Access Modifier: public
Description: Compare two Employee objects using employeeId. Return true if both employee IDs are equal; otherwise, return false.

Main Class Name: EmployeeMain
Main Method:
1. Create a HashSet<Employee>.
2. Read the number of employees dynamically.
3. Read employee IDs and names dynamically.
4. Create Employee objects and add them to the HashSet.
5. Display the hash code of each employee.
6. Display the HashSet size.*/
import java.util.*;

public class EmployeeHashCollisionUsingHashSet {
    public static void main(String[] args) {
        HashSet<Employee> emp = new HashSet<>();
        int num = Integer.parseInt(IO.readln());
        if(num > 0){
        for(int i = 0; i < num; i++){
            int id = Integer.parseInt(IO.readln());
            String name = IO.readln();
            Employee employee = new Employee(id, name);
            emp.add(employee);
            IO.println("Hash Code: "+employee.hashCode());
        }
        IO.println("HashSet Size: "+emp.size());
        } else{
            IO.println("Invalid number of employees");
        }
    }
}

class Employee{
    int  employeeId;
    String employeeName;

    Employee(int employeeId, String employeeName){
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    @Override 
    public int hashCode(){
        return 1;
    }

    @Override
    public boolean equals(Object obj){
        Employee emp = (Employee)obj;
        return this.employeeId == emp.employeeId;
    }
}
