package HomeWork.K02;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EventManagement em = new EventManagement();
        Scanner scanner = new Scanner(System.in);
        while (em.addEvent(scanner)) {
            // Sẽ tiếp tục vòng lặp vì add trả về kiểu bolean
        }
        em.displayEvents();
    }
}
