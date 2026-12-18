import java.util.ArrayList;

public class Faculty {
	public String _name;
	public University _unnamed_University_;
	public Employee _dean;
	public ArrayList<Institute> _unnamed_Institute_ = new ArrayList<Institute>();

	public void addInstitute(Institute aInstitute) {
		System.out.println("Faculty.addInstitute");
		if (aInstitute != null) {
			this._unnamed_Institute_.add(aInstitute);
		}
	}

	public void assignDean(Employee aDean) {
		System.out.println("Faculty.assignDean");
		this._dean = aDean;
	}

	public boolean hasInstitutes() {
		System.out.println("Faculty.hasInstitutes");
		return !this._unnamed_Institute_.isEmpty();
	}
}
