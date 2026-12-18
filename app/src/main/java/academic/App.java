package academic;

import java.util.List;
import java.util.Scanner;

public class App {
	public static void main(String[] args) {
		University university = new University("ВГУ");
		Faculty faculty = new Faculty("Факультет компьютерных наук");
		Department department = new Department("Информационные системы", "Воронеж, корпус 1");
		university.addFaculty(faculty);
		faculty.addDepartment(department);

		List<Lecturer> lecturers = List.of(
				new Lecturer(11, "Мария Волкова", "volkova@example.org", "Моделирование", department),
				new Lecturer(12, "Андрей Белов", "belov@example.org", "Алгоритмы", department)
		);
		StaffDirectory directory = university.getDirectory();
		for (Lecturer lecturer : lecturers) {
			directory.register(lecturer);
		}
		faculty.setDean(lecturers.getFirst());

		List<Course> courses = List.of(
				new Course(1, "Проектирование информационных систем", 3.5),
				new Course(2, "Алгоритмы и структуры данных", 4),
				new Course(3, "Компьютерная графика", 2)
		);

		System.out.println("Учебная нагрузка преподавателей");
		System.out.println("Сотрудников в реестре: " + university.getEmployeeCount());
		for (Lecturer lecturer : lecturers) {
			System.out.println(lecturer.getSocialCode() + " — " + lecturer.getFullName());
		}
		System.out.println("\nДоступные курсы");
		for (Course course : courses) {
			System.out.printf("%d — %s (%s ч/нед.)%n", course.getId(), course.getTitle(), course.getWeeklyHours());
		}

		Scanner input = new Scanner(System.in);
		while (true) {
			System.out.print("\nКод преподавателя (0 — выход): ");
			if (!input.hasNextLine()) return;
			try {
				int code = Integer.parseInt(input.nextLine().trim());
				if (code == 0) return;
				Lecturer lecturer = directory.findLecturer(code);
				if (lecturer == null) {
					System.out.println("Преподаватель не найден");
					continue;
				}

				System.out.println(lecturer.getFullName() + " — " + lecturer.calculateWeeklyLoad() + " ч/нед.");
				System.out.print("Номер курса для назначения (0 — назад): ");
				if (!input.hasNextLine()) return;
				int id = Integer.parseInt(input.nextLine().trim());
				if (id == 0) continue;
				Course course = courses.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
				if (course == null) {
					System.out.println("Курс не найден");
					continue;
				}

				if (lecturer.assignCourse(course)) {
					System.out.println("Назначен курс «" + course.getTitle() + "»");
				} else {
					System.out.println("Этот курс уже назначен преподавателю");
				}
				System.out.println("Недельная нагрузка: " + lecturer.calculateWeeklyLoad() + " ч.");
			} catch (NumberFormatException e) {
				System.out.println("Введите целое число");
			}
		}
	}
}
