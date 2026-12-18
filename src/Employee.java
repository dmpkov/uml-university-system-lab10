public abstract class Employee {
	public int _ssNo;
	public String _name;
	public String _email;
	public static int _counter;
	public Faculty _leads;

	public String getInfo() {
		System.out.println("Employee.getInfo");
		return "Employee: " + _name;
	}

	public void updateEmail(String aNewEmail) {
		System.out.println("Employee.updateEmail");
		this._email = aNewEmail;
	}
}
