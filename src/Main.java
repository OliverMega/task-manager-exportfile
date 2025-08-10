
import java.io.IOException;
import java.nio.file.Paths;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();
        FileExporter fileExporter = new FileExporter(true);

        try {
            taskManager.addTask("Learning coding", 5, true);
            taskManager.addTask("Do exercising", 2, false);
            taskManager.addTask("Helping housekeep", 4, true);

            System.out.println("All tasks: " + taskManager.listAllTasks());
            System.out.println("Pending tasks: " + taskManager.listPendingTasks());

            String tasksPath = Paths.get("Output", "allTasks.txt").toString();
            String output = taskManager.listAllTasks().stream()
            .map(Task::toString)
            .collect(Collectors.joining("\n"));
            fileExporter.export(tasksPath, output);

            String pendingPath = Paths.get("Output", "pending.txt").toString();
            String pendingOutout = taskManager.listPendingTasks().stream()
            .map(Task::toString)
            .collect(Collectors.joining("\n"));
            fileExporter.export(pendingPath, pendingOutout);

        } catch (InvalidTaskException e) {
            try {
                String errMsgPath = Paths.get("Error", "export_error.log").toString();
                fileExporter.export(errMsgPath, "Error Message: " + e.getMessage());
            } catch (IOException ioEx1) {
                ioEx1.printStackTrace();
            }
        } catch (IOException ioEx2) {
            ioEx2.printStackTrace();
        }
    }
}
