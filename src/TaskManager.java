import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();

    public void addTask(String title, int priority, boolean completed)  {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidTaskException("The title cannot be empty");
        }
        if (priority <= 1) {
            throw new InvalidTaskException("The priority must be greater than 1");
        }

        tasks.add(new Task(title, priority, completed));
    }

    public List<Task> listAllTasks() {
        // return new ArrayList<>(tasks);
        return tasks.stream()
        .sorted(Comparator.comparingInt(Task::getPriority).reversed()) // 依Priority降序
        .collect(Collectors.toList());
    }

    public List<Task> listPendingTasks() {
        return tasks.stream().filter(            // 把 List<Task> 轉成 Stream<Task>
            task -> !task.getCompleted())      // 過濾未完成的任務, completed為false
            .sorted(Comparator.comparingInt(Task::getPriority).reversed()) // 依Priority降序
            .collect(Collectors.toList());       // 收集成為新的 List
    }
}
