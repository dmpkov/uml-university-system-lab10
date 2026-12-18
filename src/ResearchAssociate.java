import java.util.ArrayList;

public class ResearchAssociate extends Employee {
	public String _fieldOfStudy;
	public ArrayList<Institute> _unnamed_Institute_ = new ArrayList<Institute>();
	public ArrayList<Participation> _unnamed_Participation_ = new ArrayList<Participation>();

	public Participation joinProject(Project aProject, int aHours) {
		System.out.println("ResearchAssociate.joinProject");
		Participation participation = new Participation();
		participation._hours = aHours;
		participation._unnamed_ResearchAssociate_ = this;
		participation._unnamed_Project_ = aProject;
		this._unnamed_Participation_.add(participation);
		if (aProject != null) {
			aProject._unnamed_Participation_.add(participation);
		}
		return participation;
	}

	public void conductResearch() {
		System.out.println("ResearchAssociate.conductResearch");
	}
}
