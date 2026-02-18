package assignment1;

public class Reservation {
	int id; 
	Room room;
	String studentName;
	TimeSlot timeSlot;
	boolean Canceled;
	boolean checkedIn;
	public Reservation(int id, Room room, TimeSlot timeSlot, String studentName, boolean Canceled, boolean CheckedIn) {
		if(id>0) {
			this.id = id;
		} else {
			throw new IllegalArgumentException("Id should be positive");
		}
		if(room!=null) {
			this.room = room;
		} else {
			throw new IllegalArgumentException("Room is null");
		}
		if(timeSlot!=null) {
			this.timeSlot = timeSlot;
		} else {
			throw new IllegalArgumentException("timeSlot is null");
		}
		if(studentName!=null && !studentName.equals("")) {
			this.studentName = studentName;
		} else {
			throw new IllegalArgumentException("studentName is blank or null");
		}
		this.Canceled = Canceled;
		this.checkedIn = CheckedIn;
	}
	public boolean isActive() {
		return !Canceled;
	}
	public boolean canCheckIn(){
		return !checkedIn;
	}
	public void cancel() {
		if(isActive()&&canCheckIn()) {
			this.Canceled = true;
		}else {
			throw new IllegalArgumentException("Already canceled or checked in");
		}
	}
	public void checkIn() {
		if(canCheckIn()&&isActive()) {
			checkedIn=true;
		}else {
			throw new IllegalArgumentException("Already canceled or checked in");
		}
	}
}
