package academic;

public class TeachingAssignment {

	Lecturer lecturer;
	Course course;

	public TeachingAssignment(Lecturer lecturer, Course course) {
		this.lecturer = lecturer;
		this.course = course;
	}

	public int getCourseId() {
		return course.getId();
	}

	public double getWeeklyHours() {
		return course.getWeeklyHours();
	}
}
