import java.util.*;
class TaskManager {
    Map<Integer, Task> idTask = new HashMap<>();
    PriorityQueue<Task> pq = new PriorityQueue<>(
        Comparator
        .comparing((Task t) -> -t.priority)
        .thenComparing((Task t) -> -t.taskId)
    );
    public TaskManager(List<List<Integer>> tasks) {
        for(List<Integer> t : tasks) {
            Task task = new Task(t.get(1), t.get(0), t.get(2));
            idTask.put(t.get(1), task);
            pq.offer(task);
        }
    }
    
    public void add(int userId, int taskId, int priority) {
        Task task = new Task(taskId, userId, priority);
            idTask.put(taskId, task);
            pq.offer(task);
    }
    
    public void edit(int taskId, int newPriority) {
        int userId = idTask.get(taskId).userId;
        idTask.remove(taskId);
        Task task = new Task(taskId, userId, newPriority);
        idTask.put(taskId, task);
        pq.offer(task);
        
    }
    
    public void rmv(int taskId) {
        idTask.remove(taskId);
    }
    
    public int execTop() {

        while(!pq.isEmpty() &&
                ((idTask.get(pq.peek().taskId) == null) || (pq.peek().priority != idTask.get(pq.peek().taskId).priority) || (pq.peek().userId != idTask.get(pq.peek().taskId).userId))
        ){
            pq.poll();
        }
        if(pq.isEmpty()){
            return -1;
        }else {
            rmv(pq.peek().taskId);
            int userID = pq.poll().userId;
            return userID;
        }
        
    }
}
class Task {
    int taskId;
    int userId;
    int priority;
    
    Task(int taskId, int userId, int priority) {
        this.taskId = taskId;
        this.userId = userId;
        this.priority = priority;
    }
}