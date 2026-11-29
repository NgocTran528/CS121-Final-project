import java.io.Serializable;

public abstract class Person implements HasMenu, Serializable {
	protected String name;
	protected int id;
	protected String PIN;

	public Person(){
		this.name = "nobody";
		this.id = 0;
		this.PIN = "0000";
	} // end constructor
	
	public Person(String name, int id, String PIN){
		this.name = name;
		this.id = id;
		setPIN(PIN);
	} // end constructor
	
	// login with no parameters asks the user
	public boolean login(){
		System.out.print("name: ");
		String tryName = input.nextLine();
		System.out.print("PIN: ");
		String tryPIN = input.nextLine();
		boolean result = login(tryName, tryPIN);
		if (result){
			System.out.println("Login Successful");
		} else {
			System.out.println("Login Failed");
		} // end if
		return result;
	} // end login
	
	// login with parameters just checks
	public boolean login(String tryName, String tryPIN){
		boolean result = false;
		if (tryName.equals(name) && tryPIN.equals(PIN)){
			result = true;
		} // end if
		return result;
	} // end login
	
	public String getName(){
		return name;
	} // end getName
	
	public void setName(String name){
		this.name = name;
	} // end setName
	
	public int getId(){
		return id;
	} // end getId
	
	public String getPIN(){
		return PIN;
	} // end getPIN
	
	public void setPIN(String PIN){
		if (PIN.matches("^\\d{4}$")){
			this.PIN = PIN;
		} else {
			this.PIN = "0000";
		} // end if
	} // end setPIN
	
	public abstract String getReport();
} // end Person
