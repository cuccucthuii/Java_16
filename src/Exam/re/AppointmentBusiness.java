package Exam.re;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class AppointmentBusiness {
    List<Appointment> list = new ArrayList<>();
    public void addAppointment(Appointment appointment) {
        list.add(appointment);
    }

    public void displayAppointments() {
        if (list.isEmpty()) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }
        list.stream()
                .sorted(Comparator.comparing(Appointment::getAppointmentDate))
                .forEach(System.out::println);
    }

    public void searchAppointmentByName(Scanner scanner) {
        if (list.isEmpty()) {
            System.err.println("Null Data!");
        } else {
            System.out.println("Nhập vào tên bệnh nhân: ");
            String name = scanner.nextLine();
            long count = list.stream()
                    .filter(list -> list.getPatientName().toLowerCase().contains(name.toLowerCase()))
                    .count();
            if (count == 0) {
                System.out.println("Không tìm thấy bệnh nhân!");
            } else {
                System.out.println("***** Tìm thấy danh sách bệnh nhân ****");
                list.stream()
                        .filter(list -> list.getPatientName().toLowerCase().contains(name.toLowerCase()))
                        .forEach(System.out::println);
                System.out.println();
            }
        }
    }

    public void updateAppointment(Scanner scanner) {
        if (list.isEmpty()) {
            System.err.println("Null Data!");
        } else {
            System.out.println("Nhập vào mã lịch hẹn: ");
            String name = scanner.nextLine();
            Optional<Appointment> optional = list.stream()
                    .filter(list -> list.getAppointmentId().toLowerCase().contains(name.toLowerCase()))
                    .findFirst();
            optional.ifPresentOrElse(o -> {
                        do {
                            System.out.println("Thông tin cuộc hẹn");
                            o.toString();
                            System.out.println("Lựa chọn thông tin cần cập nhật");
                            System.out.println("1. Cập nhật tên bệnh nhân");
                            System.out.println("2. Cập nhật số điện thoại");
                            System.out.println("3. Cập nhật ngày hẹn");
                            System.out.println("4. Cập nhật bác sĩ");
                            System.out.println("0. Thoát");
                            System.out.println("Lựa chọn của bạn: ");
                            int choice = Integer.parseInt(scanner.nextLine());
                            switch (choice) {
                                case 1:
                                    do {
                                        System.out.println("Nhập vào tên bệnh nhân: ");
                                        String newName = scanner.nextLine();
                                        if(newName.length()<10 || newName.length()>50){
                                            System.err.println("Tên phải có độ dài từ 10-50");
                                        }else{
                                            o.setPatientName(newName);
                                            break;
                                        }
                                    }while (true);
                                    break;
                                case 2:
                                    String regex = "^(0?)(3[2-9]|5[6|8|9]|7[0|6-9]|8[0-6|8|9]|9[0-4|6-9])[0-9]{7}$";
                                    do {
                                        System.out.println("Nhập vào số điện thoại: ");
                                        try {
                                            String phone = scanner.nextLine();
                                            if (phone.matches(regex)) {
                                                int phoneNew = Integer.parseInt(phone);
                                                o.setPhoneNumber(phoneNew);
                                                break;
                                            }else{
                                                System.err.println("Số điện thoại không hợp lệ!");
                                            }
                                        }catch (Exception e){
                                            System.err.println("Lỗi chưa được xác minh: Error Input Phone Number");
                                        }
                                    }while (true);
                                    break;
                                case 3:
                                    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                                    do {
                                        System.out.println("Nhập vào ngày hẹn khám ( dd/MM//yyyy): ");
                                        try {
                                            String date = scanner.nextLine();
                                            LocalDate newDate = LocalDate.parse(date, dtf);
                                            o.setAppointmentDate(newDate);
                                            break;
                                        }catch (Exception e){
                                            System.err.println("Lỗi ngày khám không hợp lệ!");
                                        }
                                    }while (true);
                                    break;
                                case 4:
                                    System.out.println("Nhập vào bác sĩ phụ trách: ");
                                    do {
                                        String doctor = scanner.nextLine();
                                        if(doctor.length() > 200){
                                            System.err.println("Độ dài không hợp lệ!");
                                        }else{
                                            o.setDoctor(doctor);
                                            break;
                                        }
                                    }while (true);
                                    break;
                                case 0:
                                    return;
                                default:
                                    System.out.println("Vui lòng chọn từ 0 - 4");
                            }
                        } while (true);
                    }
                    , () -> System.out.println("Không tìm thấy lịch hẹn"));
        }

    }

    public void deleteAppointment(String id) {
        if (list.isEmpty()) {
            System.out.println("Chưa có data!");
            return;
        }
        System.out.println("Nhập vào id: ");
        try{
        }catch (Exception e){

        }
    }

}
