public class Participation {
	public int _hours;
	public ResearchAssociate _unnamed_ResearchAssociate_;
	public Project _unnamed_Project_;

	public void addHours(int aExtraHours) {
		System.out.println("Participation.addHours");
		this._hours += aExtraHours;
	}

	public void setUnnamed_ResearchAssociate_(ResearchAssociate aUnnamed_ResearchAssociate_) {
		this._unnamed_ResearchAssociate_ = aUnnamed_ResearchAssociate_;
	}

	public ResearchAssociate getUnnamed_ResearchAssociate_() {
		return this._unnamed_ResearchAssociate_;
	}

	public void setUnnamed_Project_(Project aUnnamed_Project_) {
		this._unnamed_Project_ = aUnnamed_Project_;
	}

	public Project getUnnamed_Project_() {
		return this._unnamed_Project_;
	}
}
