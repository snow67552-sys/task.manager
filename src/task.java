import java.util.Objects;

/** Uma tarefa com título, prioridade e estado. Imutável no título para evitar erros. */
public class Task {

    public enum Priority { LOW, MEDIUM, HIGH }

    private final int id;
    private final String title;
    private final Priority priority;
    private boolean done;

    public Task(int id, String title, Priority priority) {
        this.id = id;
        this.title = Objects.requireNonNull(title, "title");
        this.priority = Objects.requireNonNull(priority, "priority");
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public Priority getPriority() { return priority; }
    public boolean isDone() { return done; }

    public void markDone() { this.done = true; }

    @Override
    public String toString() {
        return String.format("[%s] #%d %s (%s)", done ? "x" : " ", id, title, priority);
    }
}
