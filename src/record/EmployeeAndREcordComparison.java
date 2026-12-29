package record;

public class EmployeeAndREcordComparison {
public static void main(String[] args) {
	EmployeeClass cls1 = new EmployeeClass(111, "Scott");
	EmployeeClass cls2 = new EmployeeClass(111,"Scott");
	
	IO.println(cls1);
	IO.println(cls1.equals(cls2));
	IO.println(cls1.hashCode() + " : " +cls2.hashCode());
	IO.println(cls1.getId() + " : "+cls2.getId());
	IO.println("......................................");
	EmployeeRecord rec1 = new EmployeeRecord(999,"Raj");
	EmployeeRecord rec2 = new EmployeeRecord(999, "Raj");
	IO.println(rec1);
	IO.println(rec1.equals(rec2));
	IO.println(rec1.hashCode() + " : " + rec2.hashCode());
	IO.println(rec1.id() + " : " + rec2.id());
}
}
