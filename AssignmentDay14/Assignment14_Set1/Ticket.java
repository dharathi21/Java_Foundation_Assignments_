

import java.time.LocalDateTime;
import java.util.Objects;

public class Ticket {

    int ticketNumber;
    String user;
    String summary;
    String category;
    int priority;
    LocalDateTime creationTime;
    boolean resolved;

    public Ticket(int ticketNumber, String user, String summary,
                  String category, int priority,
                  LocalDateTime creationTime, boolean resolved) {

        this.ticketNumber = ticketNumber;
        this.user = user;
        this.summary = summary;
        this.category = category;
        this.priority = priority;
        this.creationTime = creationTime;
        this.resolved = resolved;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Ticket other)) return false;

        return user.equalsIgnoreCase(other.user)
                && summary.equalsIgnoreCase(other.summary);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                user.toLowerCase(),
                summary.toLowerCase());
    }

    @Override
    public String toString() {
        return ticketNumber + " | " + user + " | "
                + summary + " | " + category
                + " | Priority: " + priority
                + " | " + creationTime
                + " | Resolved: " + resolved;
    }
}