package academic;

import java.util.Collection;
import java.util.LinkedHashSet;

public class Researcher extends Employee {

	final Collection<Department> departments = new LinkedHashSet<>();
	final Collection<ProjectAssignment> projects = new LinkedHashSet<>();
	private String researchArea;

	public Researcher(int socialCode, String fullName, String email, String researchArea, Department department) {
		super(socialCode, fullName, email);
		this.researchArea = researchArea;
		joinDepartment(department);
	}

	public void joinDepartment(Department department) {
		department.attachResearcher(this);
	}
}
