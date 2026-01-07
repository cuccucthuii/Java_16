package HomeWork.K02;

import java.time.LocalDateTime;

public class Event {
    private String name;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public Event() {
    }

    public Event(String name, LocalDateTime startDate, LocalDateTime endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public String statusEvent() {
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(startDate)) {
            return "Sắp diễn ra!";
        } else if (now.isAfter(endDate)) {
            return "Đã kết thúc!";
        } else {
            return "Đang diễn ra!";
        }
    }

    @Override
    public String toString() {
        return "Event{" +
                "name= '" + name + '\'' +
                ", startDate= " + startDate +
                ", endDate= " + endDate +
                ", status= " + statusEvent() +
        '}';
    }


}
