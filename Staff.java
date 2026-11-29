// Front desk staff. Adds patients and looks at the schedule.

public class Staff extends Person {
	
	public Staff(){
		super("staff", 1, "1111"); 
	} // end constructor
	
	public Staff(String name, int id, String PIN){
		super(name, id, PIN);
	} // end constructor
	
	public int menu(){
		System.out.println();
		System.out.println("Staff Menu: " + name);
		System.out.println("0) Log out");
		System.out.println("1) List patients");
		System.out.println("2) Add a patient");
		System.out.println("3) View doctor schedules");
		System.out.println("4) View all appointments");
		System.out.print("Action: ");
		int choice = -1;
		try {
			choice = Integer.parseInt(input.nextLine());
		} catch (Exception e){
			choice = -1;
		} // end try
		return choice;
	} // end menu
	
	public void start(){
		System.out.println("Staff menu runs from the Clinic");
	} // end start
	
	public String getReport(){
		return "Staff: " + name;
	} // end getReport
} // end Staff
