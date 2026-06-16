package sorts;

public class Student implements Comparable<Student> {

    private String name;
    private String classs;
    private double avgMark;

    public Student(double avgMark, String classs, String name) {
        this.avgMark = avgMark;
        this.classs = classs;
        this.name = name;
    }

    @Override
    public String toString() {
        return name + " " + classs + " " + avgMark;
    }

    @Override
    public int compareTo(Student o) {
        return Double.compare(o.avgMark,this.avgMark);
    }
}