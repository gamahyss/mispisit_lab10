package academic;

import java.util.Collection;
import java.util.LinkedHashSet;

public class Faculty {

	Employee dean;
	final Collection<Department> departments = new LinkedHashSet<>();
	private String name;

	public Faculty(String name) {
		this.name = name;
	}

	public void setDean(Employee employee) {
		this.dean = employee;
	}

	public void addDepartment(Department department) {
		departments.add(department);
	}
}
