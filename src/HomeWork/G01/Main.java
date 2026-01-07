package HomeWork.G01;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MessageManagement messageManagement = new MessageManagement();
        Scanner scanner = new Scanner(System.in);
        while(messageManagement.createMessage(scanner)){}
    }
}
