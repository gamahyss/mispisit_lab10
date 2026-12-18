package academic;

import java.util.Collection;
import java.util.LinkedHashSet;

public class Department {

	final Collection<Researcher> researchers = new LinkedHashSet<>();
	private String name;
	private String address;

	public Department(String name, String address) {
		this.name = name;
		this.address = address;
	}

	public void attachResearcher(Researcher person) {
		researchers.add(person);
		person.departments.add(this);
	}
}
