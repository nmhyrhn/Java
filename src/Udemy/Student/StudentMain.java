package Udemy.Student;

public class StudentMain {
    public static void main(String[] args) {
        Student s = new Student();

        //setter
        s.setName("혜린");

        //getter
        System.out.println("학생 이름은 " + s.getName());
    }
}
