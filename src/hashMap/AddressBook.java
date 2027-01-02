package hashMap;
import java.util.*;
public class AddressBook {
	public static void main(String[] args) {
		Map<String,Long> addressBook = new HashMap<>();
		
		Contact contact = new Contact();
		int choice = 0;
		
		while(choice!=3) {
			IO.println("Address Book:");
			if(!contact.contacts.isEmpty()) {
//				addressBook.clear();
				addressBook.putAll(contact.contacts);
				IO.println(addressBook);
			}
			else{
				//addressBook.clear();
				IO.println("Address book is empty.");
			}
			IO.println("Options: ");
			IO.println("1. Add Contact");
			IO.println("2. Remove Contact");
			IO.println("3. Exit");
			try {
			choice = Integer.parseInt(IO.readln("Enter your choice"));
			}catch(NumberFormatException e) {
				IO.println(e.getMessage());
			}
			switch(choice) {
			case 1 ->{
				String name = IO.readln("Enter contact name: ");
				try {
					Long number = Long.parseLong(IO.readln("Enter number: "));
				
				if(name.isBlank()) {
					IO.println("Please enter name");
					break;
				}else if(number<6000000000L && number>9999999999L) {
					IO.println("Please enter valid number of 10 digits");
					break;
				}else {
				contact.addContact(name, number);
				}
				}catch(NumberFormatException e) {
					IO.println(e.getMessage());
				}
			}
			
			case 2 ->{
				String name = IO.readln("Enter name: ");
				contact.removeContact(name);
			}
			
			case 3->{
				IO.println("Exiting Address Book");
			}
			
			default->{
				IO.println("Invalid!!! choice\nchoose a valid option");
			}
			}
		}
	}
}

class  Contact{
	Map<String, Long> contacts=new HashMap<String, Long>();
	
	public void addContact(String name, Long contact) {
		contacts.put(name, contact);
	}
	
	public void removeContact(String name) {
		contacts.remove(name);
	}
}