package hashMap;
/*Develop a Java application to maintain employee IDs with their department names and retrieve all department names as a Collection.

Requirements:
Class: EmployeeDepartment

Variable:
Map<Integer, String> departments = new HashMap<>();

Methods:
1. void addEmployee(int id, String department)
   - Store the employee ID and department using put().

2. Collection<String> getDepartments()
   - Return all department names using values().

3. int totalEmployees()
   - Return the total number of stored employees using size().

Main Method:
1. Create a Scanner object.
2. Read the number of employees.
3. Read each employee ID and department name.
4. Call addEmployee() to store employee details.
5. Call getDepartments() to retrieve all department names.
6. Display all department names separated by commas.
7. Call totalEmployees() and display the total count.

Note:
Department order is not important because HashMap does not guarantee iteration order.*/
import java.util.*;

public class EmployeeDepartmentDirectoryUsingHashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.nextLine();
        EmployeeDepartment ed = new EmployeeDepartment();
        for(int i = 0; i < num; i++){
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            ed.addEmployee(id, name);
        }
        IO.print("Departments: ");
      Collection<String> list= ed.getDepartments();
         IO.println(String.join(", ",list));
        IO.println("Count: "+ed.totalEmployees());
    }
}
class EmployeeDepartment{
    Map<Integer, String> departments = new HashMap<>();

    public void addEmployee(int id, String department){
        departments.put(id,department);
    }

    public Collection<String> getDepartments(){
        return departments.values();
        
    }

    public int totalEmployees(){
        return departments.size();
    }
}
