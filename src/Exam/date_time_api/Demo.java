package Exam.date_time_api;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Demo {
    public static void main(String[] args) {
        // Lay ngay hien tai
        LocalDate localDate = LocalDate.now();
        System.out.println(localDate);

        // Lay ra gio hien tai
        LocalTime localTime = LocalTime.now();
        System.out.println(localTime);

        // Lay ngay gio hien tai
        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println(localDateTime);

        // Tao ngay sinh cua ban
        LocalDate birthDate = LocalDate.of(2005,07,16);
        System.out.println(birthDate);

        // Nam hien tai
        System.out.println("Nam hien tai: "+localDateTime.getYear());
        // Thang Hien tai
        System.out.println("Thang hien tai: "+localDateTime.getMonth());
        // Ngay trong tuan
        System.out.println("Ngay hien tai: "+localDateTime.getDayOfWeek());

        // Cong them 27 ngay
        System.out.println("Thoi gian tuong lai: "+localDate.plusDays(27));

        // Dinh dang du lieu
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Ngay sinh: "+birthDate.format(formatter));
    }
}
