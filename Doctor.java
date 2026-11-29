// A doctor in the clinic. Their open hours come from the schedule API

public class Doctor extends Person {
	
	public Doctor(){
		super();
	} // end constructor
	
	public Doctor(String name, int id, String PIN){
		super(name, id, PIN);
	} // end constructor
	
	public int menu(){
		System.out.println("Doctors do not log in to this program");
		return 0;
	} // end menu
	
	public void start(){
		System.out.println("Doctors do not log in to this program");
	} // end start
	
	public String getReport(){
		return "Doctor #" + id + ": " + name;
	} // end getReport
} // end Doctor
