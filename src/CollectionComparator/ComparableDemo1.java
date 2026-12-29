package CollectionComparator;
/*Develop a Java program using the Comparable interface to sort student objects based on their roll numbers in ascending order.

Requirements
1. BLC Class: Student

- Implement the Comparable<Student> interface.

Attributes:
- int rollNumber
- String studentName


Constructor:
- public Student(int rollNumber, String studentName) – Initialize student details.

Methods:
- public int compareTo(Student other) – Compare students based on rollNumber in ascending order.

- public void display() – Display student roll number and name.

2. Main Class: StudentMain
- Read the number of students (N) using Scanner.
- Create an ArrayList<Student>.
- Read N student roll numbers and names dynamically.
- Create and add each student object to the ArrayList.
- Use Collections.sort() to sort students based on roll numbers.
- Display all students using an enhanced for loop and the display() method.*/
import java.util.*;

public class ComparableDemo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.nextLine();
        ArrayList<Student> stud = new ArrayList<>();
        for(int i = 0; i < num; i++){
            int roll = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            stud.add(new Student(roll,name));
        }
         Collections.sort(stud);
        for(Student s : stud){
            s.display();
        }
        
    }
}

class Student implements Comparable<Student>{
    int rollNumber;
    String studentName;

    public Student(int rollNumber, String studentName){
        this.rollNumber = rollNumber;
        this.studentName = studentName;
    }

    public int compareTo(Student other){
        return Integer.compare(this.rollNumber, other.rollNumber);
    }

    public void display(){
        System.out.println("Roll Number: "+rollNumber+", Student Name: "+studentName);
    }
}

