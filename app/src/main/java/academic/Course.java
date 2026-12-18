package academic;

public class Course {

	private int id;
	private String title;
	private double weeklyHours;

	public Course(int id, String title, double weeklyHours) {
		if (!Double.isFinite(weeklyHours) || weeklyHours <= 0) {
			throw new IllegalArgumentException("Часы курса должны быть положительными");
		}
		this.id = id;
		this.title = title;
		this.weeklyHours = weeklyHours;
	}

	public int getId() {
		return this.id;
	}

	public String getTitle() {
		return this.title;
	}

	public double getWeeklyHours() {
		return this.weeklyHours;
	}
}
