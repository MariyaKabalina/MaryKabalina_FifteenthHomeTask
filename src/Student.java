import java.util.List;

public class Student {
    private String name;
    private String group;
    private int numberOfCourse;
    private List<Double> grades;
    public Student(String name, String group, int numberOfCourse, List<Double> grades) {
        this.name = name;
        this.group = group;
        this.numberOfCourse = numberOfCourse;
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public int getNumberOfCourse() {
        return numberOfCourse;
    }

    public List<Double> getGrades() {
        return grades;
    }

    public void setNumberOfCourse(int numberOfCourse) {
        this.numberOfCourse = numberOfCourse;
    }

    public double middleGrades () {
        if (grades.isEmpty()) return 0;
        double sum = 0;
        for (Double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', group='" + group + "', course=" + numberOfCourse + "}";
    }
}
