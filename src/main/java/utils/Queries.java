package utils;

public class Queries {
	public final static String insertTask="insert into Task(TaskName, Description) values(?,?);";
	public final static String deleteTask="delete from Task where taskName=? description=?";
	public final static String viewAllTask="select TaskName, Description from Task";
}
