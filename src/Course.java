public class Course {
    private String courseName;
    private String instructor;
    private Student student;

    public Course(String courseName, String instructor, Student student) {
        this.courseName = courseName;
        this.instructor = instructor;
        this.student = student;
    }

    public Course(){
        
    }
    public void getCoursesInfo(){
        System.out.println("Courses name: "+courseName+"\nInstructor: "+instructor+"\nStudent: ");
        student.studentInfo();
        student.rules();

    }

 public void coursesRules(){
        if(courseName.length() <= 2){
            System.out.println("Имя курса "+courseName+" не должно состоять из 2 букв!");
            this.courseName="Неизвестный курс!";
        }else {
            this.courseName=courseName;
        }
 }

}
