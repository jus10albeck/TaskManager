package com.gcu.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.gcu.model.TaskModel;

@Controller
@RequestMapping("/tasklist")
public class TaskListController 
{
	private static List<TaskModel> tasks = new ArrayList<>();
	
	@GetMapping("/")
	public String showTaskList(Model model) 
	{
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM HH:mm");
		LocalDate today = LocalDate.now();
		
	    if (tasks.isEmpty()) {
	        TaskModel test = new TaskModel();
	        test.setName("HARDCODED TEST");
	        test.setAddress("123 Main St");
	        test.setNotes("Test notes working");
	        test.setDateTime(LocalDateTime.now());

	        tasks.add(test);
	    }

		List<TaskModel> todayTasks = tasks.stream()
		    .filter(t -> t.getDateTime() != null &&
		                 !t.getDateTime().toLocalDate().isAfter(today))
		    .collect(Collectors.toList());
		
		List<TaskModel> futureTasks = tasks.stream()
		    .filter(t -> t.getDateTime() != null &&
		                 t.getDateTime().toLocalDate().isAfter(today))
		    .collect(Collectors.toList());
		
		model.addAttribute("todayTasks", todayTasks);
		model.addAttribute("futureTasks", futureTasks);
		
		return "taskList";
	}
	
	@PostMapping("/add")
	public String addTask(TaskModel task)
	{
		if (task.getDateTime() == null)
		{
			task.setDateTime(LocalDateTime.now());
		}
		
		tasks.add(task);
		return "redirect:/tasklist/";
	}
}
