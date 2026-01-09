public class Task {

    private int taskId;
    private String taskName;
    private int priority;
    private int executionTime;

    public Task(int taskId, String taskName, int priority, int executionTime) {
        this.taskId = taskId;
        this.taskName = taskName;
        this.priority = priority;
        this.executionTime = executionTime;
    }

    public int getTaskId() {
        return taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public int getPriority() {
        return priority;
    }

    public int getExecutionTime() {
        return executionTime;
    }
}
