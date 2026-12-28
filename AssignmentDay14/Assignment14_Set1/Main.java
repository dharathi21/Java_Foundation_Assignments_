
import java.time.LocalDateTime;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        LocalDateTime time =
                LocalDateTime.of(2026, 12, 28, 9, 0);


        List<Ticket> tickets = new ArrayList<>();

        tickets.add(new Ticket(101, "Anu", "Login issue", "Technical", 5, time.plusMinutes(1), false));
        tickets.add(new Ticket(102, "Ravi", "Payment failure", "Payment", 4, time.plusMinutes(2), false));
        tickets.add(new Ticket(103, "Priya", "Password reset", "Technical", 3, time.plusMinutes(3), true));
        tickets.add(new Ticket(104, "Kumar", "Network issue", "Network", 5, time.plusMinutes(4), false));
        tickets.add(new Ticket(105, "Anu", "Login issue", "Technical", 2, time.plusMinutes(5), false));
        tickets.add(new Ticket(106, "Ravi", "Refund request", "Payment", 3, time.plusMinutes(6), true));
        tickets.add(new Ticket(107, "Meena", "Software error", "Technical", 4, time.plusMinutes(7), false));
        tickets.add(new Ticket(108, "Arun", "Printer issue", "Hardware", 2, time.plusMinutes(8), false));
        tickets.add(new Ticket(109, "Priya", "Email issue", "Network", 4, time.plusMinutes(9), false));
        tickets.add(new Ticket(110, "Kumar", "Network issue", "Network", 3, time.plusMinutes(10), true));


        System.out.println("TASK 1: DUPLICATE REMOVAL");

        tickets.sort(
                Comparator.comparing(t -> t.creationTime));

        LinkedHashSet<Ticket> uniqueTickets =
                new LinkedHashSet<>(tickets);

        for (Ticket t : uniqueTickets) {
            System.out.println(t);
        }

        System.out.println("Unique tickets: " + uniqueTickets.size());

        System.out.println("\nTASK 2: SORTING");

        List<Ticket> sorted = new ArrayList<>(uniqueTickets);

        sorted.sort(
                Comparator.comparingInt((Ticket t) -> t.priority)
                        .reversed()
                        .thenComparing(t -> t.creationTime)
                        .thenComparingInt(t -> t.ticketNumber)
        );

        sorted.forEach(System.out::println);

        System.out.println("\nTASK 3: PRIORITY QUEUE");

        PriorityQueue<Ticket> queue = new PriorityQueue<>(
                Comparator.comparingInt((Ticket t) -> t.priority)
                        .reversed()
                        .thenComparing(t -> t.creationTime)
                        .thenComparingInt(t -> t.ticketNumber)
        );

        queue.addAll(uniqueTickets);

        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }

        System.out.println("\nTASK 4: CATEGORY REPORT");

        Map<String, Integer> categoryMap = new HashMap<>();

        for (Ticket t : uniqueTickets) {
            categoryMap.put(
                    t.category,
                    categoryMap.getOrDefault(t.category, 0) + 1
            );
        }

        System.out.println(categoryMap);

        System.out.println("\nUSER REPORT");

        Map<String, Integer> userMap = new TreeMap<>();

        for (Ticket t : uniqueTickets) {
            userMap.put(
                    t.user,
                    userMap.getOrDefault(t.user, 0) + 1
            );
        }

        System.out.println(userMap);

        System.out.println("\nTASK 5: REMOVE RESOLVED TICKETS");

        List<Ticket> remaining = new ArrayList<>(uniqueTickets);

        Iterator<Ticket> iterator = remaining.iterator();

        while (iterator.hasNext()) {

            Ticket t = iterator.next();

            if (t.resolved) {
                iterator.remove();
            }
        }

        remaining.forEach(System.out::println);

        System.out.println("Remaining tickets: " + remaining.size());
    }
}