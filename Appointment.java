// One appointment include which patient, which doctor, what time slot

import java.io.Serializable;

public class Appointment implements Serializable {
	private int patientId;
	private String patientName;
	private int doctorId;
	private String doctorName;
	private String slot;
	private String reason;
	private boolean checkedIn;
	private String note;

	public Appointment(){
		this.patientId = 0;
		this.patientName = "";
		this.doctorId = 0;
		this.doctorName = "";
		this.slot = "";
		this.reason = "";
		this.checkedIn = false;
		this.note = "";
	} // end constructor
	
	public Appointment(int patientId, String patientName, int doctorId, String doctorName, String slot, String reason){
		this.patientId = patientId;
		this.patientName = patientName;
		this.doctorId = doctorId;
		this.doctorName = doctorName;
		this.slot = slot;
		this.reason = reason;
		this.checkedIn = false;
		this.note = "";
	} // end constructor
	
	public int getPatientId(){
		return patientId;
	} // end getPatientId
	
	public int getDoctorId(){
		return doctorId;
	} // end getDoctorId
	
	public String getSlot(){
		return slot;
	} // end getSlot
	
	public boolean isCheckedIn(){
		return checkedIn;
	} // end isCheckedIn
	
	public void checkIn(){
		checkedIn = true;
	} // end checkIn
	
	public void setNote(String note){
		this.note = note;
	} // end setNote
	
	public String toString(){
		String result = slot + " | " + patientName + " with " + doctorName + " | " + reason;
		if (checkedIn){
			result = result + " | checked in";
		} // end if
		if (!note.equals("")){
			result = result + " | note: " + note;
		} // end if
		return result;
	} // end toString 
}
