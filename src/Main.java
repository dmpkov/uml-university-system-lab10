import java.util.Date;

public class Main {
	public static void main(String[] args) {
		University university = new University();
		university._name = "Technical University";

		Faculty faculty = new Faculty();
		faculty._name = "Faculty of Information Technology";
		faculty._unnamed_University_ = university;

		Institute institute = new Institute();
		institute._name = "Institute of Computer Science";
		institute._address = "Main Street 1";
		institute._unnamed_Faculty_ = faculty;

		AdministrativeEmployee admin = new AdministrativeEmployee();
		admin._ssNo = 1;
		admin._name = "Ivan Admin";
		admin._email = "admin@university.edu";

		ResearchAssociate researcher = new ResearchAssociate();
		researcher._ssNo = 2;
		researcher._name = "Petr Researcher";
		researcher._email = "petr@university.edu";
		researcher._fieldOfStudy = "Artificial Intelligence";

		Lecturer lecturer = new Lecturer();
		lecturer._ssNo = 3;
		lecturer._name = "Anna Lecturer";
		lecturer._email = "anna@university.edu";
		lecturer._fieldOfStudy = "Mathematics";

		Course course = new Course();
		course._name = "Algorithms";
		course._id = 101;
		course._hours = 48.0f;

		Project project = new Project();
		project._name = "AI Research Lab";
		project._start = new Date(1700000000000L);
		project._end = new Date(1702592000000L);

		Participation participation = new Participation();
		participation._hours = 10;
		participation._unnamed_ResearchAssociate_ = researcher;
		participation._unnamed_Project_ = project;

		System.out.println("University: " + university._name);
		university.addFaculty(faculty);
		faculty.addInstitute(institute);
		faculty.assignDean(admin);

		admin.registerEmployee(researcher);
		admin.registerEmployee(lecturer);
		admin.assignInstitute(researcher, institute);
		institute.addResearchAssociate(researcher);

		System.out.println("Faculty has institutes: " + faculty.hasInstitutes());
		System.out.println("Institute has free capacity: " + institute.hasFreeCapacity());
		System.out.println("Total employees: " + university.getTotalEmployees());

		System.out.println(researcher.getInfo());
		researcher.updateEmail("petr.new@university.edu");
		System.out.println("Updated email: " + researcher._email);
		researcher.conductResearch();

		Participation joined = researcher.joinProject(project, 20);
		System.out.println("Joined project hours: " + joined._hours);
		joined.addHours(5);
		System.out.println("Participation hours after addHours: " + joined._hours);
		participation.addHours(2);
		System.out.println("Initial participation hours after addHours: " + participation._hours);

		System.out.println("Project duration days: " + project.getDurationDays());
		project.extendDeadline(new Date(1705276800000L));
		System.out.println("Project new deadline: " + project._end);

		course.addLecturer(lecturer);
		lecturer.teachCourse(course);
		course.updateHours(60.0f);
		System.out.println("Course hours: " + course._hours);
		System.out.println("Lecturer course load: " + lecturer.getCourseLoad());

		System.out.println("Main finished successfully");
	}
}
