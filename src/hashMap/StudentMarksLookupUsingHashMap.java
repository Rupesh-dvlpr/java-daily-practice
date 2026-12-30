package hashMap;
/*Develop a Java application to store and retrieve students' marks using their names as keys.

Requirements:
Class: StudentMarks

Variable:
Map<String, Integer> marks = new HashMap<>();

Methods:
1. void addMark(String name, int mark)
   - Store the student's name and marks using put().

2. int getMark(String name)
   - Retrieve the student's marks using get().
   - Return -1 if the student is not found.

Main Method:
1. Create a Scanner object.
2. Read the number of students.
3. Read each student's name and marks.
4. Call addMark() to store each student's details.
5. Read the name whose marks need to be retrieved.
6. Call getMark() and print the returned value.
*/
import java.util.*;

public class StudentMarksLookupUsingHashMap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.nextLine();
        StudentMarks student = new StudentMarks();
        for(int i = 0; i < num; i++){
            String name = sc.nextLine();
            int mark = sc.nextInt();
            sc.nextLine();
            student.addMarks(name, mark);
        }
        String retrieve = sc.nextLine();
        IO.println(student.getMark(retrieve));
    }
}
class StudentMarks{
    Map<String, Integer> marks = new HashMap<>();

    public void addMarks(String name, int mark){
        marks.put(name, mark);
    }

    public int getMark(String name){
        if(marks.containsKey(name))
       return marks.get(name);
       else
       return -1;
    }
}
