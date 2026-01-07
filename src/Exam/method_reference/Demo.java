package Exam.method_reference;

import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        Student student1 = new Student("SV001","Nguyen Van A",22);
        Student student2 = new Student("SV002","Nguyen Van B",18);
        Student student3 = new Student("SV003","Nguyen Van C",25);
        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);

        // In thoong tin sinh vien su dung forEach
        System.out.println("THÔNG TIN SINH VIÊN SỬ DỤNG FOR EACH");
        for (Student student : students) {
            System.out.println(student);
        }

        //THÔNG TIN SINH VIÊN FOREACH COLLECTION + Lambda
        System.out.println("THÔNG TIN SINH VIÊN FOREACH COLLECTION + LAMBDA");
        students.forEach(student -> System.out.println(student));

        // In thoong tin sinh vien su dung Foreach collection + lambda + method + method reference
        System.out.println("THONG TIN SINH VIEN VOI Foreach collection + lambda + method + method reference");
        students.forEach(System.out::println);
    }
}
