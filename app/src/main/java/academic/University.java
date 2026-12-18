package academic;

import java.util.Collection;
import java.util.LinkedHashSet;

public class University {

	final Collection<Faculty> faculties = new LinkedHashSet<>();
	private final StaffDirectory directory = new StaffDirectory();
	private String name;

	public University(String name) {
		this.name = name;
	}

	public void addFaculty(Faculty faculty) {
		faculties.add(faculty);
	}

	public int getEmployeeCount() {
		return directory.size();
	}

	public StaffDirectory getDirectory() {
		return directory;
	}
}
