package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.TaskDTO;

import java.sql.ResultSet;

import model.Task;
import utils.DBConnection;
import utils.Queries;

public class TaskDao {
	Connection c=DBConnection.getInstance().getConnection();
	
	
	public boolean addTaskToDB(String task, String description) {
		try {

			if(c != null) {
			PreparedStatement ps=c.prepareStatement(Queries.insertTask,Statement.RETURN_GENERATED_KEYS);
			ps.setString(1,task);
			ps.setString(2, description);
			ps.executeUpdate();
			return true;
			}
			else {
				System.out.println("Hello c null");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
	public boolean deleteTaskToDB(String task,String description) {
		try {
			
			if(c != null) {
			
			PreparedStatement ps=c.prepareStatement(Queries.insertTask);
			ps.setString(1,task);
			ps.setString(2, description);
			ps.executeUpdate();
			return true;
			
			}
			else {
				System.out.println("Hello c null");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
			
		}
		return false;
	}
	
	
	public List<Task> viewAllTask() {
		List <Task> taskList=new ArrayList<>();
		try {
			if(c != null) {
				Statement s=c.createStatement();
				ResultSet rs=s.executeQuery(Queries.viewAllTask);
				while(rs.next()) {
					
					String taskName=rs.getString(1);
					String des=rs.getString(2);
					Task t=new Task(taskName, des);
					taskList.add(t);
				}
				return taskList;
				
				}
				else {
					System.out.println("Hello c null");
				}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return taskList;
	}
}
