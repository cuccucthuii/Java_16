package HomeWork.K02;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EventManagement {
    private  List<Event> events =  new ArrayList<>();
    private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    public boolean addEvent(Scanner scanner) {
        Event event = new Event();

        System.out.println("Enter event name ( or Exit ): ");
        do {
            String name = scanner.nextLine();
            if (name.equals("") || name.isEmpty()) {
                System.err.println("Invalid name!");
            }else if (name.equalsIgnoreCase("exit")) {
                return false;
            }else{
                event.setName(name);
                break;
            }
        }while (true);
        System.out.println("Enter start date (dd/MM/yyyy HH:mm): ");
        LocalDateTime startDate = null;
        do {
            try {
                startDate = LocalDateTime.parse(scanner.nextLine(), dtf);
                event.setStartDate(startDate);
                break;
            }catch (DateTimeParseException e){
                System.err.println("Invalid date!");
            }
        }while (true);
        System.out.println("Enter end date (dd/MM/yyyy HH:mm): ");
        LocalDateTime endDate = null;
        do {
            try {
                endDate = LocalDateTime.parse(scanner.nextLine(), dtf);
                if (endDate.isBefore(startDate)){
                    System.err.println("End date is before start date!");
                    continue;
                }
                event.setEndDate(endDate);
                break;
            }catch (DateTimeParseException e){
                System.err.println("Invalid date!");
            }
        }while (true);

        events.add(event);
        System.out.println("Add event successfully!");
        return true;
    }

    public void displayEvents(){
        if (events.isEmpty()){
            System.out.println("No events found!");
        }else {
            events.forEach(System.out::println);
        }
    }

}
