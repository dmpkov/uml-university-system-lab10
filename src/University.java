import java.util.ArrayList;

public class University {
	public String _name;
	public ArrayList<Faculty> _unnamed_Faculty_ = new ArrayList<Faculty>();

	public void addFaculty(Faculty aFaculty) {
		System.out.println("University.addFaculty");
		if (aFaculty != null) {
			this._unnamed_Faculty_.add(aFaculty);
		}
	}

	public int getTotalEmployees() {
		System.out.println("University.getTotalEmployees");
		return 0;
	}
}
