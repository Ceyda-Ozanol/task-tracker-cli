import java.io.*;
import java.time.LocalDateTime;
import java.util.*;

public class TaskManager {
    private static final String FILE_NAME = "tasks.json";

    public List<Task> loadTasks() {
        List<Task> tasks = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return tasks;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String json = br.readLine();
            if (json != null && json.startsWith("[") && json.endsWith("]")) {
                json = json.substring(1, json.length() - 1).trim();
                if (!json.isEmpty()) {
                    String[] parts = json.split("\\},\\{");
                    for (String part : parts) {
                        part = part.replace("{", "").replace("}", "");
                        Map<String, String> map = new HashMap<>();
                        for (String kv : part.split(",")) {
                            String[] pair = kv.split(":", 2);
                            String key = pair[0].replace("\"", "").trim();
                            String val = pair[1].replace("\"", "").trim();
                            map.put(key, val);
                        }

                        Task t = new Task(Integer.parseInt(map.get("id")), map.get("description"));
                        t.setStatus(map.get("status"));
                        t.setCreatedAt(LocalDateTime.parse(map.get("createdAt")));
                        t.setUpdatedAt(LocalDateTime.parse(map.get("updatedAt")));
                        tasks.add(t);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading tasks file.");
        }
        return tasks;
    }

    public void saveTasks(List<Task> tasks) {
        try (FileWriter fw = new FileWriter(FILE_NAME)) {
            fw.write("[");
            for (int i = 0; i < tasks.size(); i++) {
                fw.write(tasks.get(i).toJson());
                if (i < tasks.size() - 1) fw.write(",");
            }
            fw.write("]");
        } catch (IOException e) {
            System.out.println("Error saving tasks file.");
        }
    }
}
