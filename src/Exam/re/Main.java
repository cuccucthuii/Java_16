package Exam.re;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static AppointmentBusiness ab = new AppointmentBusiness();
    public static List<Appointment> appointments = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("*********************QUẢN LÝ LỊCH HẸN********************");
            System.out.println("1. Thêm lịch hẹn");
            System.out.println("2. Hiển thị danh sách lịch hẹn");
            System.out.println("3. Tìm kiếm lịch hẹn theo tên bệnh nhân");
            System.out.println("4. Cập nhật lịch hẹn theo mã lịch hẹn");
            System.out.println("5. Xóa lịch hẹn theo mã lịch hẹn");
            System.out.println("6. Thống kê");
            System.out.println("7. Thoát");
            System.out.println("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    addAppointment(scanner);
                    break;
                case 2:
                    displayAppointment();
                    break;
                case 3:
                    ab.searchAppointmentByName(scanner);
                    break;
                case 4:
                    ab.updateAppointment(scanner);
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                default:
            }
        } while (true);
    }

    public static void addAppointment(Scanner scanner) {
        Appointment appointment = new Appointment();
        System.out.println("Nhập thông tin cuộc hẹn: ");
        appointment.inputData(scanner);
        ab.addAppointment(appointment);
        System.out.println("Thêm cuộc hẹn thành công!");
    }

    public static void displayAppointment() {
        ab.displayAppointments();
    }


}
