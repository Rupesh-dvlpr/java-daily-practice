package hashSet;
/*Create a student program using HashSet. Store roll numbers and understand that duplicate values are not added to the Set.

Requirements:
BLC Class Name: StudentRollNumbers
Attributes:
rollNumbers    Set<Integer>

Constructor:
- Implement a parameterized constructor to initialize rollNumbers.

Method 1: addRollNumber()
- Access Modifier: public
- Return Type: void
- Parameter: int rollNumber

Description:
- Add the roll number to the Set.

Method 2: displayRollNumbers()
- Access Modifier: public
- Return Type: void
- No parameters.

Description:
- Display all roll numbers.
- Display the total number of unique roll numbers.

Main Class Name: StudentRollNumbersMain
Main Method:
1. Read the number of roll numbers.
2. Create a HashSet<Integer>.
3. Create a StudentRollNumbers object.
4. Read and add each roll number using addRollNumber().
5. Call displayRollNumbers().
*/
import java.util.*;

public class Unique_Student_Roll_Number_Management_Using_HashSet {
    public static void main(String[] args) {
        int num = Integer.parseInt(IO.readln());

        HashSet<Integer> rollNumbers = new HashSet<>();
        StudentRollNumbers students = new StudentRollNumbers(rollNumbers);

        if(num>0){
            
        
        for(int i = 0; i < num; i++){
            int rollN = Integer.parseInt(IO.readln());
                students.addRollNumber(rollN);
        }
        students.displayRollNumbers();
        }else{
            IO.println("Invalid number of roll numbers");
        }
    }
}

class StudentRollNumbers{
    Set<Integer> rollNumbers;
    StudentRollNumbers(Set<Integer> rollNumbers){
        this.rollNumbers = rollNumbers;
    }

    public void addRollNumber(int rollNumber){
        rollNumbers.add(rollNumber);
    }

    public void displayRollNumbers(){
        System.out.println("Roll Numbers: " + rollNumbers);
        System.out.println("Set size: "+rollNumbers.size());
    }


}