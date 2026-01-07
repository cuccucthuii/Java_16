package HomeWork.G01;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MessageManagement {
    List<Message> messages = new ArrayList<>();

    public boolean createMessage(Scanner scanner) {
        Message message = new Message();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("Nhap ten nguoi gui 'exit' de thoat: ");
        String sender = "";
        do {
            try {
                sender = scanner.nextLine();
                if (sender.isEmpty()) {
                    System.out.println("Ten nguoi gui khong duoc de trong!");
                } else if (sender.equalsIgnoreCase("exit")) {
                    return false;
                } else {
                    message.setSender(sender);
                    break;
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        } while (true);

        System.out.println("Nhập nội dung tin nhắn: ");
        String content = "";
        do {
            try {
                content = scanner.nextLine();
                if (content.isEmpty()) {
                    System.out.println("Tin nhắn không được để trống!");
                } else {
                    message.setContent(content);
                    break;
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
        } while (true);

        LocalDateTime now = LocalDateTime.now();
        message.setTimestamp(now);

        messages.add(message);

        System.out.println("Nhập 'history' để xem lịch sử - 'filter' để lọc tin nhắn theo người gửi - 'date' để lọc theo ngày: ");
        String choice = "";
        do {
            choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("history")) {
                System.out.println("Lịch sử chat: ");
                messages.forEach(System.out::println);
                break;
            }else if (choice.equalsIgnoreCase("date")) {
                System.out.println("Nhập ngày (dd/MM/yyyy): ");
               try {
                   LocalDate date = LocalDate.parse(scanner.nextLine(), dtf);
                   System.out.println("Tin nhắn trong ngày: "+date.format(dtf));
                   messages.stream()
                           .filter(message1 -> message1.getTimestamp().toLocalDate().equals(date))
                           .forEach(System.out::println);
                   break;
               }catch (DateTimeParseException e){
                   System.err.println("Lỗi nhập ngày! "+e.getMessage());
               }
            }else if (choice.equalsIgnoreCase("filter")) {
                System.out.println("Nhập tên người gửi để lọc: ");
                String filter = scanner.nextLine();
                System.out.println("Tin nhắn từ: "+filter);
                messages.stream()
                        .filter(message1 -> message1.getSender().equalsIgnoreCase(filter))
                        .forEach(System.out::println);
                break;

            }else{
                System.err.println("Nhập không đúng định dạng!");
            }
        } while (true);
        return true;
    }
}
