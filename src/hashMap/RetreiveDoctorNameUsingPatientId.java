package hashMap;
/*A hospital maintains a mapping between patient IDs and doctor names.
Given a patient ID, retrieve and display the doctor assigned to that patient using a Map.

Use the get(Object key) method to fetch the value associated with the given key.

Input Format
--------------------
First line: an integer n representing the number of patient–doctor entries
Next n lines:
patient ID (integer)
doctor name (string)
Last line: patient ID to retrieve

Output Format
-----------------------
Print the doctor name mapped to the given patient ID*/
import java.util.*;

public class RetreiveDoctorNameUsingPatientId {
    public static void main(String[] args) {
        Map<Integer,String> hospital = new HashMap<>();
        int num = Integer.parseInt(IO.readln().trim());
        for(int i = 0; i < num; i++){
            Integer patientId = Integer.parseInt(IO.readln().trim());
            String doctorName = IO.readln();
            hospital.put(patientId, doctorName);
        }
        Integer retrieve = Integer.parseInt(IO.readln().trim());
        IO.println(hospital.get(retrieve));
    }
}
