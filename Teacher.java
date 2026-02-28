public class Teacher extends Person {

    private String department;
    private String[] courses;

    // Constructor
    public Teacher(String firstName, String lastName, String gender,
                   String department, String[] courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }

    // Getters and Setters
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String[] getCourses() {
        return courses;
    }

    public void setCourses(String[] courses) {
        this.courses = courses;
    }

    // toString
    
    public String toString() {
        return super.toString() +
               ", Department: " + department +
               ", Courses: " + String.join(", ", courses);
    }

    // equals
    public boolean equals(Teacher t) {
        if (t == null) return false;
        if (!super.equals(t)) return false;
        if (!this.department.equals(t.department)) return false;
        if (this.courses.length != t.courses.length) return false;

        for (int i = 0; i < courses.length; i++) {
            if (!courses[i].equals(t.courses[i]))
                return false;
        }
        return true;
    }
}