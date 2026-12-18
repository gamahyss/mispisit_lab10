package academic;

public abstract class Employee {

	private int socialCode;
	private String fullName;
	private String email;

	protected Employee(int socialCode, String fullName, String email) {
		this.socialCode = socialCode;
		this.fullName = fullName;
		this.email = email;
	}

	public int getSocialCode() {
		return this.socialCode;
	}

	public String getFullName() {
		return this.fullName;
	}
}
