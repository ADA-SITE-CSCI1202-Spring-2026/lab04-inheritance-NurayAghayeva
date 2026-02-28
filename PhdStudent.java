public class PhdStudent extends Student {

    private String department;
    private String[] courses;

    // Constructor
    public PhdStudent(String firstName, String lastName, String gender,
                      String studentId, String department, String[] courses) {
        super(firstName, lastName, gender, studentId);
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
    public boolean equals(PhdStudent pStud) {
        if (pStud == null) return false;
        if (!super.equals(pStud)) return false;
        if (!this.department.equals(pStud.department)) return false;
        if (this.courses.length != pStud.courses.length) return false;

        for (int i = 0; i < courses.length; i++) {
            if (!courses[i].equals(pStud.courses[i]))
                return false;
        }
        return true;
    }
}