package CollectionComparator;
/*Develop a Java program using the Comparator interface to sort employee objects alphabetically by their names without modifying the natural ordering of the Employee class.

Requirements:
1. BLC Class: Employee

Attributes:
- int employeeId
- String employeeName

Constructor:
- public Employee(int employeeId, String employeeName) – Initialize employee details.

Method:
- public void display() – Display employee ID and name.

2. Main Class: EmployeeMain
- Read the number of employees (N) using Scanner.
- Create an ArrayList<Employee>.
- Read N employee IDs and names dynamically.
- Create and add each employee object to the ArrayList.
- Create a Comparator<Employee> using a lambda expression to compare employee names alphabetically.
- Use Collections.sort() with the Comparator to sort employees.
- Display all employees using an enhanced for loop and the display() method.*/
import java.util.*;

public class ComparableDemo3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.nextLine();
        ArrayList<Employee> emp = new ArrayList<>();
        for(int i = 0; i<num ; i++){
            int id = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();

            emp.add(new Employee(id,name));
        }

        Comparator<Employee> compared = (e1,e2)->
            e1.getEmployeeName().compareToIgnoreCase(e2.getEmployeeName());
        
        
        Collections.sort(emp,compared);
        for(Employee e: emp){
            e.display();
        }
    }
}


class Employee{
    int employeeId;
    String employeeName;

    public Employee(int employeeId, String employeeName){
        this.employeeId = employeeId;
        this.employeeName = employeeName;
    }

    public String getEmployeeName(){
        return employeeName;
    }
    
    public void display(){
        System.out.println("Employee ID: "+employeeId+", Employee Name: "+employeeName);
    }
}
