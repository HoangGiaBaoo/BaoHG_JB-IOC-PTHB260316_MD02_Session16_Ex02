import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EventManagement {
    static List<Event> events = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public static void main(String[] args) {
        while (true) {
            String name = readNonEmpty("Nhập tên sự kiện (hoặc 'exit' để thoát):\n");
            if (name.equalsIgnoreCase("exit")) break;

            LocalDateTime start = readDateTime("Nhập thời gian bắt đầu (dd-MM-yyyy HH:mm):\n");
            LocalDateTime end   = readDateTime("Nhập thời gian kết thúc (dd-MM-yyyy HH:mm):\n");

            events.add(new Event(name, start, end));
        }

        System.out.println("Danh sách sự kiện:");
        for (Event e : events) {
            System.out.println(e + " [" + e.checkStatus() + "]");
        }
    }

    static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println("Can not enter empty string");
        }
    }

    static LocalDateTime readDateTime(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = sc.nextLine().trim();
            try {
                return LocalDateTime.parse(input, FMT);
            } catch (DateTimeParseException e) {
                System.out.println("Enter not valid date");
            }
        }
    }
}