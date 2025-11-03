import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SetStudents {
    private List<Student> students;
    public SetStudents() {
        students = new ArrayList<>();
    }

    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void checkStudents() {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            double mf = student.middleGrades();
            if (mf < 3) {
                iterator.remove();
            } else {
                student.setNumberOfCourse(student.getNumberOfCourse() + 1);
            }
        }
    }

    public void printStudents() {
        for (Student s : students) {
            System.out.println(s);
        }
    }
    public static void printStudents(List<Student> students, int course) {
        for (Student s : students) {
            if (s.getNumberOfCourse() == course) {
                System.out.println(s.getName());
            }
        }
    }
}

