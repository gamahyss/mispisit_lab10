package academic;

import java.util.Collection;
import java.util.LinkedHashSet;

public class StaffDirectory {

	final Collection<Employee> employees = new LinkedHashSet<>();

	public void register(Employee employee) {
		for (Employee current : employees) {
			if (current.getSocialCode() == employee.getSocialCode()) {
				throw new IllegalArgumentException("Код сотрудника уже занят");
			}
		}
		employees.add(employee);
	}

	public Lecturer findLecturer(int code) {
		for (Employee employee : employees) {
			if (employee.getSocialCode() == code && employee instanceof Lecturer lecturer) {
				return lecturer;
			}
		}
		return null;
	}

	public int size() {
		return employees.size();
	}
}
