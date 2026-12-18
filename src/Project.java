import java.util.ArrayList;
import java.util.Date;

public class Project {
	public String _name;
	public Date _start;
	public Date _end;
	public ArrayList<Participation> _unnamed_Participation_ = new ArrayList<Participation>();

	public int getDurationDays() {
		System.out.println("Project.getDurationDays");
		if (this._start == null || this._end == null) {
			return 0;
		}
		long diff = this._end.getTime() - this._start.getTime();
		return (int) (diff / (1000L * 60L * 60L * 24L));
	}

	public void extendDeadline(Date aNewEnd) {
		System.out.println("Project.extendDeadline");
		this._end = aNewEnd;
	}
}
