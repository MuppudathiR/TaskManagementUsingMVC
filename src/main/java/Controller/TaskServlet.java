package Controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

import org.json.JSONObject;

import com.fasterxml.jackson.databind.ObjectMapper;

import dao.TaskDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Task;

/**
 * Servlet implementation class TaskServlet
 */
@WebServlet("/TaskServlet")
public class TaskServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public TaskServlet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		TaskDao allTask=new TaskDao();
		List<Task> all=allTask.viewAllTask();
		ObjectMapper obmap=new ObjectMapper();
		String json=obmap.writeValueAsString(all);
		response.getWriter().write(json);
		}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		StringBuilder sb = new StringBuilder();
		
		BufferedReader reader = request.getReader();
		String line;
		while ((line = reader.readLine()) != null) {
			sb.append(line);
		}
		JSONObject responseObject;
		try {
//			System.out.println(sb.toString());
			JSONObject requestObject = new JSONObject(sb.toString());
			String task = requestObject.getString("task");
			String description = requestObject.getString("description");

			System.out.println(task);
			System.out.println(description);

			System.out.println("Hello");
			System.out.println(sb.toString());
			responseObject = new JSONObject();

			if (task != null && !task.isEmpty()) {
				
				TaskDao assTask=new TaskDao();
				if(assTask.addTaskToDB(task,description)) {
					responseObject.put("StatusCode", 200);
					responseObject.put("message", "Description got from frontend");

				}
				else {
					responseObject.put("StatusCode", 400);
					responseObject.put("message", "Task not added");
					
				}
								
			} 
			else {
				responseObject.put("StatusCode", 400);
				responseObject.put("message", "Task is Empty");
			}
			

		} catch (Exception e) {
			
			System.out.println("error occuren in insert task servlet");
			System.out.println(e.getMessage());
			e.printStackTrace();
			
		}
	}
	}

