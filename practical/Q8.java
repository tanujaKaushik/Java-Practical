// Composition: Course is part of Department
class Course {
    String name;
    int credits;

    Course(String name, int credits) {
        this.name = name;
        this.credits = credits;
    }

    void show() {
        System.out.println("- " + name + " (" + credits + " credits)");
    }
}

class Department {
    String name;
    Course[] courses;

    Department(String name, Course[] courses) {
        this.name = name;
        this.courses = courses;
    }

    void show() {
        System.out.println("Department: " + name);
        for (Course c : courses) c.show();
    }
}

// Aggregation: University has Departments
class Q8 {
// class University {
    String name;
    Department[] departments;

    Q8(String name, Department[] departments) {
    // University(String name, Department[] departments) {
        this.name = name;
        this.departments = departments;
    }

    void show() {
        System.out.println("University: " + name);
        for (Department d : departments) d.show();
    }

    public static void main(String[] args) {
        Course[] csCourses = {
            new Course("Data Structures", 4),
            new Course("Algorithms", 3)
        };
        Course[] mathCourses = {
            new Course("Calculus", 4),
            new Course("Linear Algebra", 3)
        };

        Department cs = new Department("Computer Science", csCourses);
        Department math = new Department("Mathematics", mathCourses);

        // University uni = new University("TechVille University", new Department[]{cs, math});
        Q8 uni = new Q8("NPU University", new Department[]{cs, math});
        uni.show();
    }
}
