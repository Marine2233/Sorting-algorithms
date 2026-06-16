package generics.systemMarksStudents;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Student {
    public static void main(String[] args) {
        Map<Student,Integer> map = new HashMap<>();
        map.put(new Student("Olia","01"),5);
        map.put(new Student("Anna","01"),5);
        map.put(new Student("NeAnna","01"),5);
        map.put(new Student("NeOlia","01"),5);

        System.out.println(map.size());

    }
    private String nane;
    private String studentIdCard;

    public Student(String nane, String studentIdCard) {
        this.nane = nane;
        this.studentIdCard = studentIdCard;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentIdCard, student.studentIdCard);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentIdCard);
    }
}
