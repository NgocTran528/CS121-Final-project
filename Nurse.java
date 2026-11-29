// A nurse checks patients in and adds notes to appointments

public class Nurse extends Person {

	public Nurse(){
		super("nurse", 1, "2222");
	} // end constructor
	
	public Nurse(String name, int id, String PIN){
		super(name, id, PIN);
	} // end constructor
	
	public int menu(){
		System.out.println();
		System.out.println("Nurse Menu: " + name);
		System.out.println("0) Log out");
		System.out.println("1) View all appointments");
		System.out.println("2) Check in a patient");
		System.out.println("3) Add a note to an appointment");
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
		System.out.println("Nurse menu runs from the Clinic");
	} // end start
	
	public String getReport(){
		return "Nurse: " + name;
	} // end getReport
} // end Nurse
