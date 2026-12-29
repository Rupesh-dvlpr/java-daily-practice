package record;

public record EmployeeRecord(Integer id, String name){
	public EmployeeRecord{
		if(id<0) {
			System.err.println("id must be positive");
		}
	}
}
