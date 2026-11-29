// A linked list of appointment

import java.io.Serializable;

public class AppointmentList implements Serializable {
	private AppointmentNode head;

	public AppointmentList(){
		head = null;
	} // end constructor
	
       // add a new appointment to the end of the list
       public void add(Appointment appt){
       		AppointmentNode newNode = new AppointmentNode(appt);
		if (head == null){
			head = newNode;
		} else {
			AppointmentNode current = head;
			while (current.getNext() != null){
				current = current.getNext();
			} // end while
			current.setNext(newNode);
		} // end if
       } // end add
	
       // is this doctor already booked at this slot?
	public boolean isTaken(int doctorId, String slot){
		boolean result = false;
		AppointmentNode current = head;
		while (current != null){
			Appointment a = current.getData();
			if (a.getDoctorId() == doctorId && a.getSlot().equals(slot)){
				result = true;
			} // end if
			current = current.getNext();
		} // end while
		return result;
	} // end isTaken
	
	// find one appointment by patient and slot
	public Appointment find(int patientId, String slot){
		Appointment result = null;
		AppointmentNode current = head;
		while (current != null){
			Appointment a = current.getData();
			if (a.getPatientId() == patientId && a.getSlot().equals(slot)){
				result = a;
			} // end if
			current = current.getNext();
		} // end while
		return result;
	} // end find 
	
	// remove the appointment for this patient at this slot
	public boolean remove(int patientId, String slot){
		boolean removed = false;
		AppointmentNode previous = null;
		AppointmentNode current = head;
		while (current != null && !removed){
			Appointment a = current.getData();
			if (a.getPatientId() == patientId && a.getSlot().equals(slot)){
				if (previous == null){
					head = current.getNext();
				} else {
					previous.setNext(current.getNext());
				} // end if
				removed = true;
			} else {
				previous = current;
				current = current.getNext();
			} // end if 
		} // end while
		return removed;
	} // end remove
	
	// print every appointment
	public void printAll(){
		if (head == null){
			System.out.println("(no appointments)");
		} // end if 
		AppointmentNode current = head;
		while (current != null){
			System.out.println(current.getData());
			current = current.getNext();
		} // end while
	} // end printAll
	
	// print appointment for one patient
	public int printForPatient(int patientId){
		int count = 0;
		AppointmentNode current = head;
		while (current != null){
			Appointment a = current.getData();
			if (a.getPatientId() == patientId){
				count = count + 1;
				System.out.println(count + ") " + a);
			} // end if
			current = current.getNext();
		} // end while
		if (count == 0){
			System.out.println("(no appointment)");
		} // end if
		return count;
	} // end printForPatient
} // end AppointmentList
