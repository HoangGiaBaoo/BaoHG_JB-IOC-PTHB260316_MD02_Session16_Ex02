import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Event {
    private String name;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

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

    public String checkStatus() {
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(startDate)) return "Sắp tới";
        if (now.isAfter(endDate))    return "Đã qua";
        return "Đang diễn ra";
    }

    @Override
    public String toString() {
        return "Event{name='" + name + "', startDate=" + startDate.format(FMT)
                + ", endDate=" + endDate.format(FMT) + "}";
    }
}