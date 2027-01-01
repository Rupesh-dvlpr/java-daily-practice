package hashMap;
/*Create a Scenario based program on Course Registration System using HashMap where multiple students can be added in a particular course.
[See the Test cases].

In the HashMap, Course Name will be the HashMap key, where as List<String>
will become HashMap value.

Coding Requirements :
---------------------
Take an ELC class CourseRegistration with main method.

In this main method create one HashMap object which takes Course name(String) as a key and Students name (List<String>) as a value.

Create Scanner class object to perform various operation on CourseRegistration system by using switch case.


--- Course Registration Menu ---
1. Register student to course [use V computeIfAbsent(key, Function<T,R>)]
2. Remove student from course [use V computeIfPresent(key, BiFunction<T,U,R>)]
3. View course-wise student list
4. Exit
Enter your choice:  


Test Cases for Output :
-----------------------
Test Case 1 :
-------------
--- Course Registration Menu ---
1. Register student to course
2. Remove student from course
3. View course-wise student list
4. Exit
Enter your choice: 1
Enter course name: Java
Enter student name: Raj
Raj registered to Java

--- Course Registration Menu ---
1. Register student to course
2. View course-wise student list
3. Remove student from course
4. Exit
Enter your choice: 2

 Course ? Students List:
Java ? [Ravi, Ankita, Sneha]
HTML ? [Raj, Rohit]
Python ? [Scott, Smith]

--- Course Registration Menu ---
1. Register student to course
2. View course-wise student list
3. Remove student from course
4. Exit
Enter your choice: 3
Enter course name: HTML
Enter student name to remove: Raj
Raj : has removed from HTML


--- Course Registration Menu ---
1. Register student to course
2. View course-wise student list
3. Remove student from course
4. Exit
Enter your choice: 4
Exiting Course Registration System.
*/
import java.util.*;
public class CourseRegistrationSystem {

	public static void main(String[] args) {
		Map<String, List<String>> course = new HashMap<>();
		int choice = 0;
		Scanner sc = new Scanner(System.in);
		while(choice!=4) {
			System.out.println("--- Course Registration Menu ---");
			System.out.println("1. Register student to course ");
			System.out.println("2. Remove student from course ");
			System.out.println("3. View course-wise student list");
			System.out.println("4. Exit");
			System.out.println("=================================");
			System.out.print("Enter your choice: ");
			choice = sc.nextInt();
			sc.nextLine();
			switch(choice) {
			case 1->{
				System.out.print("Enter course name: ");
				String courseName = sc.nextLine();
				System.out.print("Enter student name: ");
				String studentName = sc.nextLine();		
				course.computeIfAbsent(courseName, k->new ArrayList<>()).add(studentName);
			}
			
			case 2->{
				System.out.print("Enter course name: ");
				String courseName = sc.nextLine();
				System.out.print("Enter student name to remove: ");
				String studentName = sc.nextLine();	
				course.computeIfPresent(courseName, (k,v)->{
					v.remove(studentName);
					return v;				
				});
				System.out.println(studentName+": has removed from "+courseName);
			}
			
			case 3->{
				if (course.isEmpty()) {
			        System.out.println("No courses registered yet!");
			    } else {
			        for (Map.Entry<String, List<String>> entry : course.entrySet()) {
			            System.out.println(entry.getKey() + " : " + entry.getValue());
			        }}				
			}
			
			case 4->{
				System.out.println("Exiting Course Registration System.");
			}
			
			default-> IO.println("Enter valid choice");
			}
			
			
			
		}
		sc.close();
	}

}
