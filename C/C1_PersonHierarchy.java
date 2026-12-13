package C;

abstract class Person {
    private int id;
    private String name;

    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract String getRole();

    public String describe() {
        return "ID: " + id + ", Name: " + name + ", Role: " + getRole();
    }
}

class Student extends Person {
    private String course;

    public Student(int id, String name, String course) {
        super(id, name);
        this.course = course;
    }

    public String getRole() {
        return "Student";
    }

    public String getCourse() {
        return course;
    }
}

class Faculty extends Person {
    private String department;

    public Faculty(int id, String name, String department) {
        super(id, name);
        this.department = department;
    }

    public String getRole() {
        return "Faculty";
    }

    public String getDepartment() {
        return department;
    }
}

public class C1_PersonHierarchy {
    public static void main(String[] args) {
        Person[] people = {
            new Student(101, "Anita", "Computer Science"),
            new Student(102, "Bharath", "Information Technology"),
            new Faculty(201, "Ramesh", "Computer Science"),
            new Faculty(202, "Priya", "Mathematics")
        };
        int studentCount = 0;
        int facultyCount = 0;

        for (Person person : people) {
            System.out.println(person.describe());

            if (person instanceof Student student) {
                System.out.println("Course: " + student.getCourse());
                studentCount++;
            } else if (person instanceof Faculty faculty) {
                System.out.println("Department: " + faculty.getDepartment());
                facultyCount++;
            }
            System.out.println();
        }
        System.out.println("Total Students: " + studentCount);
        System.out.println("Total Faculty: " + facultyCount);

    }
}

