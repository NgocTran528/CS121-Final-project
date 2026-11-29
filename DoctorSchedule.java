// Same shape as one doctor in schedules.json so Gson can fill it in

public class DoctorSchedule {
	public int doctorId;
	public String name;
	public String[] slots;

	public DoctorSchedule(){
		this.doctorId = 0;
		this.name = "";
		this.slots = new String[0];
	} // end constructor
	
	public DoctorSchedule(int doctorId, String name, String[] slots){
		this.doctorId = doctorId;
		this.name = name;
		this.slots = slots;
	} // end constructor
	
	public String toString(){
		String result = "Dr. " + name + " (id " + doctorId + " ):";
		for (int i = 0; i < slots.length; i++){
			result = result + "\n " + slots[i];
		} // end for
		return result;
	} // end toString
} // end DoctorSchedule
