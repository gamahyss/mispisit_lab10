package academic;

public class ProjectAssignment {

	Researcher researcher;
	ResearchProject project;
	private int hours;

	public ProjectAssignment(Researcher researcher, ResearchProject project, int hours) {
		changeHours(hours);
		this.researcher = researcher;
		this.project = project;
		researcher.projects.add(this);
		project.participants.add(this);
	}

	public int getHours() {
		return this.hours;
	}

	public void changeHours(int hours) {
		if (hours <= 0) {
			throw new IllegalArgumentException("Количество часов должно быть положительным");
		}
		this.hours = hours;
	}
}
