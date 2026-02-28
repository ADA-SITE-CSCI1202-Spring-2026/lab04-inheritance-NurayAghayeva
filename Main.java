public class Main {

    public static void main(String[] args) {

        String[] teacherCourses = {"Math", "PP2"};
        String[] phdCourses = {"AI", "Machine Learning"};

        Teacher teacher1 = new Teacher("Hasan", "Naghiyev", "Male",
                "Computer Science", teacherCourses);

        Student student1 = new Student("Nuray", "Aghayeva", "Female",
                "P23796");

        PhdStudent phd1 = new PhdStudent("Gunay", "Ibrahimli", "Female",
                "P12345", "Engineering", phdCourses);

        System.out.println(teacher1);
        System.out.println(student1);
        System.out.println(phd1);

        // Testing equals
        Teacher teacher2 = new Teacher("Hasan", "Naghiyev", "Male",
                "Computer Science", teacherCourses);

        System.out.println("teacher1 equals teacher2: " +
                teacher1.equals(teacher2));
    }
}