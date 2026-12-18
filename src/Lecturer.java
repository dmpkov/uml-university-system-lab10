import java.util.ArrayList;

public class Lecturer extends ResearchAssociate {
	public ArrayList<Course> _teaches = new ArrayList<Course>();

	public void teachCourse(Course aCourse) {
		System.out.println("Lecturer.teachCourse");
		if (aCourse != null) {
			this._teaches.add(aCourse);
		}
	}

	public float getCourseLoad() {
		System.out.println("Lecturer.getCourseLoad");
		float load = 0.0f;
		for (Course course : this._teaches) {
			if (course != null) {
				load += course._hours;
			}
		}
		return load;
	}
}
