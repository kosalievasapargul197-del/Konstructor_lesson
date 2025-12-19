//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Student student1 = new Student("Tom",23,89);
        Student student2 = new Student("Bill",10,45);

        Course course1 = new Course("Java","Ilon Mask",student1);
        Course course2 = new Course("JS","Sacha",student2);

        course1.getCoursesInfo();
        course1.coursesRules();
        course2.getCoursesInfo();
        course2.coursesRules();



    }
}