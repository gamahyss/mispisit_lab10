package academic;

import java.util.Collection;
import java.util.LinkedHashSet;

public class Lecturer extends Researcher {

	final Collection<TeachingAssignment> assignments = new LinkedHashSet<>();

	public Lecturer(int socialCode, String fullName, String email, String researchArea, Department department) {
		super(socialCode, fullName, email, researchArea, department);
	}

	public boolean assignCourse(Course course) {
		if (teaches(course.getId())) {
			return false;
		}
		return assignments.add(new TeachingAssignment(this, course));
	}

	public boolean teaches(int courseId) {
		return assignments.stream().anyMatch(a -> a.getCourseId() == courseId);
	}

	public double calculateWeeklyLoad() {
		return assignments.stream().mapToDouble(TeachingAssignment::getWeeklyHours).sum();
	}
}
