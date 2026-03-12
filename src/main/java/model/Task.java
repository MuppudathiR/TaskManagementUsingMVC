package model;

public class Task {
	public String task;
	public String description;
	public Task(){}
	
	Task(String task){
		this(task,"none");
	}
	public Task(String task,String description){
		this.task=task;
		this.description=description;
	}
	
	
	String getTask(){
		return task;
	}
	String getDescription() {
		return description;
	}

	public void setTask(String task) {
		this.task = task;
	}

	public void setDescription(String description) {
		this.description = description;
	}
}
