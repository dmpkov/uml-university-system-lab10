import java.util.ArrayList;

public class Course {
	public String _name;
	public int _id;
	public float _hours;
	public ArrayList<Lecturer> _teaches = new ArrayList<Lecturer>();

	public void addLecturer(Lecturer aLecturer) {
		System.out.println("Course.addLecturer");
		if (aLecturer != null) {
			this._teaches.add(aLecturer);
		}
	}

	public void updateHours(float aNewHours) {
		System.out.println("Course.updateHours");
		this._hours = aNewHours;
	}
}
