package academic;

import java.time.LocalDate;
import java.util.Collection;
import java.util.LinkedHashSet;

public class ResearchProject {

	final Collection<ProjectAssignment> participants = new LinkedHashSet<>();
	private String title;
	private LocalDate startDate;
	private LocalDate endDate;

	public ResearchProject(String title, LocalDate startDate, LocalDate endDate) {
		if (endDate.isBefore(startDate)) {
			throw new IllegalArgumentException("Дата окончания раньше даты начала");
		}
		this.title = title;
		this.startDate = startDate;
		this.endDate = endDate;
	}

	public String getTitle() {
		return this.title;
	}

	public int getTotalHours() {
		return participants.stream().mapToInt(ProjectAssignment::getHours).sum();
	}
}
