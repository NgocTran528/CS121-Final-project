// A patient can see, book, and cancel their own appointments

public class Patient extends Person {
	
	public Patient(){
		super();
	} // end constructor
	

	public Patient(String name, int id, String PIN){
		super(name, id, PIN);
	} // end constructor
	
	public int menu(){
		System.out.println();
		System.out.println("Patient Menu: " + name);
		System.out.println("0) log out");
		System.out.println("1) View my appointments");
		System.out.println("2) Book an appointment");
		System.out.println("3) Cancel an appointment");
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
		System.out.println("Patient menu runs from the Clinic");
	} // end start
	
	public String getReport(){
		return "Patient #" + id + ": " + name;
	} // end getReport
} // end Patient
