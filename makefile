GSON= gson-2.8.9.jar
CP = $(GSON):.

Clinic.class: Clinic.java HasMenu.class Person.class Patient.class Doctor.class Nurse.class Staff.class Appointment.class AppointmentNode.class AppointmentList.class DoctorSchedule.class ScheduleList.class
	javac -g -cp $(CP) Clinic.java

HasMenu.class: HasMenu.java
	javac -g HasMenu.java

Person.class: Person.java HasMenu.class
	javac -g Person.java

Patient.class: Patient.java Person.class
	javac -g Patient.java

Doctor.class: Doctor.java Person.class
	javac -g Doctor.java

Nurse.class: Nurse.java Person.class
	javac -g Nurse.java

Staff.class: Staff.java Person.class
	javac -g Staff.java

Appointment.class: Appointment.java
	javac -g Appointment.java

AppointmentNode.class: AppointmentNode.java Appointment.class
	javac -g AppointmentNode.java

AppointmentList.class: AppointmentList.java AppointmentNode.class
	javac -g AppointmentList.java

DoctorSchedule.class: DoctorSchedule.java
	javac -g DoctorSchedule.java

ScheduleList.class: ScheduleList.java DoctorSchedule.class
	javac -g ScheduleList.java

run: Clinic.class
	java -cp $(CP) Clinic

clean:
	rm -f *.class clinic.dat
