// One node in the linked list of appointments

import java.io.Serializable;

public class AppointmentNode implements Serializable {
	private Appointment data;
	private AppointmentNode next;

	public AppointmentNode(){
		this.data = null;
		this.next = null;
	} // end constructor
	
	public AppointmentNode(Appointment data){
		this.data = data;
		this.next = null;
	} // end constructor

	public Appointment getData(){
		return data;
	}  // end getData
	
	public AppointmentNode getNext(){
		return next;
	} // end getNext
	
	public void setNext(AppointmentNode next){
		this.next = next;
	} // end setNext 
} // end AppointmentNode
