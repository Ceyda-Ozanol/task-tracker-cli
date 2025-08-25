import java.util.*;

public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        List<Task> tasks = manager.loadTasks();

        if (args.length < 1) {
            System.out.println("Usage: task-cli <command> [options]");
            return;
        }

        String cmd = args[0];
        switch (cmd) {
            case "add":
                String desc = String.join(" ", Arrays.copyOfRange(args, 1, args.length));
                int id = tasks.size() + 1;
                tasks.add(new Task(id, desc));
                manager.saveTasks(tasks);
                System.out.println("Task added successfully (ID: " + id + ")");
                break;

            case "update":
                int updateId = Integer.parseInt(args[1]);
                String newDesc = String.join(" ", Arrays.copyOfRange(args, 2, args.length));
                tasks.stream()
                    .filter(t -> t.getId() == updateId)
                    .forEach(t -> t.setDescription(newDesc));
                manager.saveTasks(tasks);
                System.out.println("Task updated successfully (ID: " + updateId + ")");
                break;

            case "delete":
                int deleteId = Integer.parseInt(args[1]);
                tasks.removeIf(t -> t.getId() == deleteId);
                manager.saveTasks(tasks);
                System.out.println("Task deleted successfully (ID: " + deleteId + ")");
                break;

            case "mark-in-progress":
                int progId = Integer.parseInt(args[1]);
                tasks.stream()
                    .filter(t -> t.getId() == progId)
                    .forEach(t -> t.setStatus("in-progress"));
                manager.saveTasks(tasks);
                System.out.println("Task marked as in progress (ID: " + progId + ")");
                break;

            case "mark-done":
                int doneId = Integer.parseInt(args[1]);
                tasks.stream()
                    .filter(t -> t.getId() == doneId)
                    .forEach(t -> t.setStatus("done"));
                manager.saveTasks(tasks);
                System.out.println("Task marked as done (ID: " + doneId + ")");
                break;

            case "list":
                String filter = (args.length > 1) ? args[1] : "";
                tasks.stream()
                     .filter(t -> filter.isEmpty() || t.getStatus().equals(filter))
                     .forEach(System.out::println);
                break;

            default:
                System.out.println("Unknown command: " + cmd);
        }
    }
}
