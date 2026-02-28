public class Student extends Person {

    private String studentId;

    // Constructor
    public Student(String firstName, String lastName, String gender,
                   String studentId) {
        super(firstName, lastName, gender);
        this.studentId = studentId;
    }

    // Getter and Setter
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    // toString
    
    public String toString() {
        return super.toString() +
               ", Student ID: " + studentId;
    }

    // equals
    public boolean equals(Student s) {
        if (s == null) return false;
        return super.equals(s) &&
               this.studentId.equals(s.studentId);
    }
}