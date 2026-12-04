// Main program. Ties staff, nurse, patients, doctor schedule and the appoinment list together

import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;
import java.net.*;
import com.google.gson.*;

public class Clinic implements HasMenu {
	public static final String SCHEDULE_URL = "https://raw.githubusercontent.com/NgocTran528/CS121-Final-project/main/schedules.json";
	
	private Staff staff;
	private Nurse nurse;
	private ArrayList<Patient> patients;
	private AppointmentList appointments;
	private ScheduleList schedules;

	public static void main(String[] args){
		new Clinic();
	} // end main
	
	public Clinic(){
		staff = new Staff();
		nurse = new Nurse();
		patients = new ArrayList<Patient>();
		appointments = new AppointmentList();
		schedules = new ScheduleList();

		loadData();
		loadSchedules();
		start();
		saveData();
	} // end constructor
	
	public int menu(){
		System.out.println();
		System.out.println("Clinic Menu");
		System.out.println("0) Exit");
		System.out.println("1) Staff login");
		System.out.println("2) Nurse login");
		System.out.println("3) Patient login");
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
		int choice = menu();
		while (choice != 0){
			if (choice == 1){
				if (staff.login()){
					startStaff();
				} // end if
			} else if (choice == 2) {
				if (nurse.login()){
					startNurse();
				} // end if
			} else if (choice == 3){
				loginAsPatient();
			} else {
				System.out.println("Not a valid choice");
			} // end if
			choice = menu();
		} // end while
		System.out.println("Goodbye");
	} // end start
	
	// Staff
	
	public void startStaff(){
		int choice = staff.menu();
		while (choice != 0){
			if (choice == 1){
				listPatients();
			} else if (choice == 2){
				addPatient();
			} else if (choice == 3){
				schedules.printAll();
			} else if (choice == 4){
				appointments.printAll();
			} else {
				System.out.println("Not a valid choice");
			} // end if
			choice = staff.menu();
		} // end while
	} // end startStaff
	
	public void listPatients(){
		for (Patient p : patients){
			System.out.println(p.getReport());
		} // end for
	} // end listPatients
	
	public void addPatient(){
		System.out.print("Patient name: ");
		String name = input.nextLine();
		System.out.print("4 digit PIN: ");
		String pin = input.nextLine();
		int id = patients.size() + 1;
		patients.add(new Patient(name, id, pin));
		System.out.println("Added patient #" + id + " " + name);
	} // end add Patient
	
	// Nurse
	
	public void startNurse(){
		int choice = nurse.menu();
		while (choice != 0){
			if (choice == 1){
				appointments.printAll();
			} else if (choice == 2){
				checkIn();
			} else if (choice == 3) {
				addNote();
			} else if (choice == 4){
				listPatients();
			} else {
				System.out.println("Not a valid choice");
			} // end if
			choice = nurse.menu();
		} // end while
	} // end startNurse

	// search patients by name, returns the id or -1 if not found
	public int findPatientId(String name){
		int result = -1;
		for (Patient p: patients){
			if (p.getName().equalsIgnoreCase(name)){
				result = p.getId();
			} // end if
		} // end for
		return result;
	} // end findPatientId

	// ask for patient id and slot, give back that appointment or null
	public Appointment pickAppointment(){
		appointments.printAll();
		System.out.print("Patient name or id: ");
		String who = input.nextLine();
		int pid = -1;
		try {
			pid = Integer.parseInt(who);
		} catch (Exception e){
			pid = findPatientId(who);
		} // end try
		if (pid == -1){
			System.out.println("No patient named " + who);
			return null;
		} // end if
		System.out.print("Slot (like 2026-12-01 9:00): ");
		String slot = input.nextLine();
		Appointment appt = appointments.find(pid, slot);
		if (appt == null){
			System.out.println("Could not find that appointment");
		} // end if
		return appt;
	} // end pickAppointment
	
	public void checkIn(){
		Appointment appt = pickAppointment();
		if (appt != null){
			appt.checkIn();
			System.out.println("Checked in: " + appt);
		} // end if
	} // end checkIn
	
	public void addNote(){
		Appointment appt = pickAppointment();
		if (appt != null){
			System.out.print("Note: ");
			appt.setNote(input.nextLine());
			System.out.println("Saved: " + appt);
		} // end if
	} // end addNote
	
	// patient
	public void loginAsPatient(){
		System.out.print("name: ");
		String name = input.nextLine();
		System.out.print("PIN: ");
		String pin = input.nextLine();
		Patient current = null;
		for (Patient p : patients){
			if (p.login(name, pin)){
				current = p;
			} // end if
		} // end for 
		if (current == null){
			System.out.println("Login Failed");
		} else {
			System.out.println("Login Successful");
			startPatient(current);
		} // end if
	} // end loginAsPatient
	
	public void startPatient(Patient p){
		int choice = p.menu();
		while (choice != 0){
			if (choice == 1){
				appointments.printForPatient(p.getId());
			} else if (choice == 2) {
				bookAppointment(p);
			} else if (choice == 3){
				cancelAppointment(p);
			} else {
				System.out.println("Not a valid choice");
			} // end if
			choice = p.menu();
		} // end while
	} // end startPatient
	
	// This is where the API meets the appointment list.
	// Show the doctors, then show only the slots nobody has taken yet
	public void bookAppointment(Patient p) {
		// step 1: pick a doctor from the API schedule
		System.out.println("Doctors: ");
		for (int i = 0; i < schedules.doctors.length; i++){
			DoctorSchedule d = schedules.doctors[i];
			System.out.println(d.doctorId + ") Dr. " + d.name);
		} // end for
		System.out.print("Doctor id: ");
		int docId = -1;
		try {
			docId = Integer.parseInt(input.nextLine());
		} catch (Exception e){
			docId = -1;
		} // end try
		DoctorSchedule doc = schedules.findDoctor(docId);
		if (doc == null){
			System.out.println("No doctor with that id");
			return;
		} // end if

		// step 2: build the list of open slots
		ArrayList<String> open = new ArrayList<String>();
		for (int i = 0; i < doc.slots.length; i++){
			String slot = doc.slots[i];
			if (!appointments.isTaken(doc.doctorId, slot)){
				open.add(slot);
			} // end if
		} // end for
		if (open.size() == 0){
			System.out.println("Dr. " + doc.name + " has no open slots");
			return;
		} // end if

		// step 3: let the patient pick one
		System.out.println("Open slots for Dr. " + doc.name + ":");
		for (int i = 0; i < open.size(); i++){
			System.out.println((i + 1) + ") "+ open.get(i));
		} // end for
		System.out.print("Pick a slot number: ");
		int pick = -1;
		try {
			pick = Integer.parseInt(input. nextLine());
		} catch (Exception e){
			pick = -1;
		} // end try
		if (pick < 1 || pick > open.size()){
			System.out.print("Not a valid slot");
			return;
		} // end if
		String slot = open.get(pick - 1);

		// step 4: make the appointment
		System.out.print("Reason for visit: ");
		String reason = input.nextLine();
		Appointment appt = new Appointment(p.getId(), p.getName(), doc.doctorId, doc.name, slot, reason);
		appointments.add(appt);
		System.out.println("Booked: " + appt);
	} // end bookAppointment 
	
	public void cancelAppointment(Patient p){
		int count = appointments.printForPatient(p.getId());
		if (count == 0){
			return;
		} // end if
		System.out.print("Slot to cancel (like 2026-12-01 9:00): ");
		String slot = input.nextLine();
		if (appointments.remove(p.getId(), slot)){
			System.out.println("Cancelled");
		} else {
			System.out.println("You have no appointment at that slot");
		} // end if
	} // end cancelAppointment
	
	// API
	
	// reads whatever text comes back from a URL
	public String readStringFromURL(String query){
		String result = "";
		try {
			URL url = new URL(query);
			BufferedReader reader = new BufferedReader(
					new InputStreamReader(url.openStream()));
			String line = reader.readLine();
			while (line != null){
				result = result + line + "\n";
				line = reader.readLine();
			} // end while
			reader.close();
		} catch (Exception e){
			System.out.println("Could not read URL: " + e.getMessage());
		} // end try
		return result;
	} // end readStringFromURL
	
	// turn the JSON string into a ScheduleList object with Gson
	public ScheduleList parseSchedules(String json){
		Gson gson = new GsonBuilder().create();
		return gson.fromJson(json, ScheduleList.class);
	} // end parseSchedules
	
	public void loadSchedules(){
		String json = readStringFromURL(SCHEDULE_URL);
		ScheduleList result = null;
		if (!json.equals("")){
			try {
				result = parseSchedules(json);
			} catch (Exception e){
				System.out.println("Could not parse schedules: " + e.getMessage());
			} // end try
		} // end if
		if (result == null || result.doctors == null){
			System.out.println("Could not load schedules from API, using sample data");
			result = sampleSchedules();
		} else {
			System.out.println("Loaded " + result.doctors.length + " doctor schedules from API");
		} // end if
		schedules = result;
	} // end loadSchedules
	
	// backup in case the internet is down
	public ScheduleList sampleSchedules(){
		ScheduleList s = new ScheduleList();
		s.doctors = new DoctorSchedule[2];
		String[] smith = {"2026-12-01 9:00", "2026-12-01 10:00", "2026-12-01 11:00"};
		String[] lee = {"2026-12-01 13:00", "2026-12-01 14:00"};
		s.doctors[0] = new DoctorSchedule(1, "Smith", smith);
		s.doctors[1] = new DoctorSchedule(2, "Lee", lee);
		return s;
	} // end sampleSchedules
	
	// save and load
	
	public void loadSamplePatients(){
		patients.add(new Patient("Alice", 1, "1234"));
		patients.add(new Patient("Bob", 2, "5678"));
	} // end loadSamplePatients
	
	public void saveData(){
		try{
			FileOutputStream file = new FileOutputStream("clinic.dat");
			ObjectOutputStream out = new ObjectOutputStream(file);
			out.writeObject(patients);
			out.writeObject(appointments);
			out.close();
			System.out.println("Saved clinic.dat");
		} catch (Exception e){
			System.out.println("Could not save: " + e.getMessage());
		} // end try
	} // end saveData 
	
	@SuppressWarnings("unchecked")
	public void loadData(){
		try {
			FileInputStream file = new FileInputStream("clinic.dat");
			ObjectInputStream in = new ObjectInputStream(file);
			patients = (ArrayList<Patient>) in.readObject();
			appointments = (AppointmentList) in.readObject();
			in.close();
			System.out.println("Loaded clinic.dat");
		} catch (Exception e){
			System.out.println("Could not load clinic.dat, using sample patients");
			loadSamplePatients();
		} // end try
	} // end loadData
} // end Clinic
