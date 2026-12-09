import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** Cuida da lista de tarefas. Toda a lógica fica aqui, longe da entrada e saída de texto. */
public class TaskManager {

    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task add(String title, Task.Priority priority) {
        Task task = new Task(nextId++, title, priority);
        tasks.add(task);
        return task;
    }

    public boolean complete(int id) {
        Optional<Task> found = findById(id);
        found.ifPresent(Task::markDone);
        return found.isPresent();
    }

    /** Devolve uma cópia ordenada: prioridade mais alta primeiro, depois pelo id. */
    public List<Task> listByPriority() {
        List<Task> sorted = new ArrayList<>(tasks);
        sorted.sort(Comparator
                .comparing(Task::getPriority, Comparator.reverseOrder())
                .thenComparingInt(Task::getId));
        return Collections.unmodifiableList(sorted);
    }

    private Optional<Task> findById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return Optional.of(task);
            }
        }
        return Optional.empty();
    }
}
