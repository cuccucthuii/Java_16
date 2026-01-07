package Exam.re;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Appointment {
    public String appointmentId;
    public String patientName;
    public int phoneNumber;
    public LocalDate appointmentDate;
    public String doctor;
    public static int count = 1;

    public Appointment() {
        this.appointmentId = String.format("A%04d",count++);
    }

    public Appointment(String patientName, int phoneNumber, LocalDate appointmentDate, String doctor) {
        this.patientName = patientName;
        this.phoneNumber = phoneNumber;
        this.appointmentDate = appointmentDate;
        this.doctor = doctor;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDate appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }
    //✓ Mã lịch hẹn (appointmentId): Chuỗi gồm 6 ký tự không trùng lặp
    //✓ Tên bệnh nhân (patientName): là một chuỗi có từ 10-50 ký tự
    //✓ Số điện thoại liên hệ (phoneNumber): là một chuỗi có định dạng
    //số điện thoại di động tại Việt Nam
    //✓ Ngày hẹn khám (appointmentDate): có kiểu dữ liệu LocalDate có
    //định dạng dd/MM/yyyy
    //✓ Bác sĩ phụ trách (doctor): là một chuỗi có tối đa 200 ký tự
    public void inputData(Scanner scanner){
        namePatient(scanner);
        phoneNumber(scanner);
        appointmentDate(scanner);
        doctor(scanner);
    }

    public void namePatient(Scanner scanner){
       do {
           System.out.println("Nhập vào tên bệnh nhân: ");
           String name = scanner.nextLine();
           if(name.length()<10 || name.length()>50){
               System.err.println("Tên phải có độ dài từ 10-50");
           }else{
               this.patientName = name;
               break;
           }
       }while (true);
    }
    public void phoneNumber(Scanner scanner){
        String regex = "^(0?)(3[2-9]|5[6|8|9]|7[0|6-9]|8[0-6|8|9]|9[0-4|6-9])[0-9]{7}$";
        do {
            System.out.println("Nhập vào số điện thoại: ");
            try {
                String phone = scanner.nextLine();
                if (phone.matches(regex)) {
                    this.phoneNumber = Integer.parseInt(phone);
                    break;
                }else{
                    System.err.println("Số điện thoại không hợp lệ!");
                }
            }catch (Exception e){
                System.err.println("Lỗi chưa được xác minh: Error Input Phone Number");
            }
        }while (true);
    }
    public void appointmentDate(Scanner scanner){
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        do {
            System.out.println("Nhập vào ngày hẹn khám ( dd/MM//yyyy): ");
            try {
                this.appointmentDate = dtf.parse(scanner.nextLine(), LocalDate::from);
                break;
            }catch (Exception e){
                System.err.println("Lỗi ngày khám không hợp lệ!");
            }
        }while (true);
    }
    public void doctor(Scanner scanner){
        System.out.println("Nhập vào bác sĩ phụ trách: ");
        do {
            String doctor = scanner.nextLine();
            if(doctor.length() > 200){
                System.err.println("Độ dài không hợp lệ!");
            }else{
                this.doctor = doctor;
                break;
            }
        }while (true);
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "\n  appointmentId   = '" + appointmentId + '\'' +
                "\n  patientName     = '" + patientName + '\'' +
                "\n  phoneNumber     = '" + phoneNumber + '\'' +
                "\n  appointmentDate = '" + appointmentDate + '\'' +
                "\n  doctor          = '" + doctor + '\'' +
                "\n}";
    }


}
