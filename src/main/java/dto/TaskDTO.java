package dto;

import model.Task;

public class TaskDTO {
	
	public Task addTask(String taskName, String description) {
		return new Task(taskName,description);
	}
	
}
