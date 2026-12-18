import java.util.ArrayList;

public class Institute {
	public String _name;
	public String _address;
	public Faculty _unnamed_Faculty_;
	public ArrayList<ResearchAssociate> _unnamed_ResearchAssociate_ = new ArrayList<ResearchAssociate>();

	public void addResearchAssociate(ResearchAssociate aResearcher) {
		System.out.println("Institute.addResearchAssociate");
		if (aResearcher != null) {
			this._unnamed_ResearchAssociate_.add(aResearcher);
		}
	}

	public boolean hasFreeCapacity() {
		System.out.println("Institute.hasFreeCapacity");
		return this._unnamed_ResearchAssociate_.size() < 10;
	}
}
