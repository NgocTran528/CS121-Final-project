// Same as the top level of schedules.json

public class ScheduleList {
	public DoctorSchedule[] doctors;

	public ScheduleList(){
		this.doctors = new DoctorSchedule[0];
	} // end constructor
	
	// find a doctor's schedule by id, null if not found
	public DoctorSchedule findDoctor(int doctorId){
		DoctorSchedule result = null;
		for (int i = 0; i < doctors.length; i++){
			if (doctors[i].doctorId == doctorId){
				result = doctors[i];
			} // end if
		} // end for
		return result;
	} // end findDoctor
	
	public void printAll(){
		for (int i = 0; i < doctors.length; i++){
			System.out.println(doctors[i]);
		} // end for
	} // end printAll
} // end ScheduleList
