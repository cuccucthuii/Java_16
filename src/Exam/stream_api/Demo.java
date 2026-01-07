package Exam.stream_api;

import Exam.method_reference.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Demo {
    public static void main(String[] args) {
        Student student1 = new Student("SV001","Nguyen Van A",22);
        Student student2 = new Student("SV002","Nguyen Van B",18);
        Student student3 = new Student("SV003","Nguyen Van C",25);
        Student student4 = new Student("SV004","Nguyen Van D",27);
        Student student5 = new Student("SV005","Nguyen Van A",19);
        Student student6 = new Student("SV006","Nguyen Van F",19);
        List<Student> students = new ArrayList<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);
        students.add(student4);
        students.add(student5);
        students.add(student6);

        // In ra thong tin cac sinh vien co tuoi >= 21
        students.stream()//B1. Chuyen tu Collection/ mang sang stream()
                .filter(student -> student.getStudentAge() >= 21) // Thao tac trung gian
                .forEach(System.out::println);
        System.out.println("*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*");
        // In ra thong tin cac sinh vien co tuoi tu 18 - 20 toi da 2 sv
        students.stream()
                .filter(student -> student.getStudentAge() >= 18 && student.getStudentAge() <= 20)
                .limit(2)
                .forEach(System.out::println);
        System.out.println("*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*");
        // In ra thong tin sinh vien thu 3,4 trong list
        students.stream()
                .skip(2)
                .limit(2)
                .forEach(System.out::println);
        System.out.println("*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*");
        //4. Nhan 2 gia tri tuoi sinh vien
        students.stream()
                .map(student -> student.getStudentAge()*2)
                .forEach(System.out::println);
        System.out.println("*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*");
        //5. Sap xep sinh vien theo tuoi tang dan
        students.stream()
                .sorted(Comparator.comparing(Student::getStudentAge))
                .forEach(System.out::println);
        System.out.println("*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*");
        // sap xep sinh vien theo tuoi giam dan
        students.stream()
                .sorted(Comparator.comparing(Student::getStudentAge).reversed())
                .forEach(System.out::println);
        System.out.println("*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*_*");
        // Neu sinh vien bang tuoi nhau thi sap xep theo ten tang dan
        students.stream()
                .sorted(Comparator.comparing(Student::getStudentAge).reversed().thenComparing(Student::getStudentName))
                .forEach(System.out::println);

        // Tao danh sach sinh vien gom nhung sinh vien co tuoi > 21 cua list student
        List<Student> list = students.stream()
                .filter(student -> student.getStudentAge() > 21)
//                .collect(Collectors.toList());
                .toList();

        // Kiem tra trong list co student nao 20 tuoi khong
        System.out.println("Student 20: "+students.stream().anyMatch(student -> student.getStudentAge() == 20));

        // Xem tat ca sinh vien deu co tuoi > 18
        System.out.println("Ket qua 2: "+students.stream().allMatch(student -> student.getStudentAge() > 20));

        // Xem tat ca sinh vien co tuoi != 20 khong
        System.out.println("Ketes qua 3: "+students.stream().noneMatch(student -> student.getStudentAge() == 20));

        // In ra so luong sinh vien co tuoi > 19
        long count = students.stream().filter(student -> student.getStudentAge() > 19).count();
        System.out.println("So sinh vien > 19: "+count);

    }
}
