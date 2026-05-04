package com.gcu.controller;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.gcu.model.TaskModel;

@Controller
@RequestMapping("/recurringtasks")
public class RecurringTasksController 
{
	private static List<TaskModel> dailyTasks = new ArrayList<>();
	private static List<TaskModel> weeklyTasks = new ArrayList<>();
	private static List<TaskModel> monthlyTasks = new ArrayList<>();
	
	@GetMapping("/")
	public String showRecurringTasks(Model model) 
	{
	    model.addAttribute("dailyTasks", dailyTasks);
	    model.addAttribute("weeklyTasks", weeklyTasks);
	    model.addAttribute("monthlyTasks", monthlyTasks);
	
	    return "recurringTasks";
	}

	@PostMapping("/addDaily")
	public String addDailyTask(@RequestParam String name,
	                          @RequestParam(required = false) String time,
	                          @RequestParam String address,
	                          @RequestParam String notes)
	{
	    TaskModel task = new TaskModel();
	
	    String formattedTime = null;
	
	    if (time != null && !time.trim().isEmpty()) {
	        formattedTime = java.time.LocalTime.parse(time)
	                .format(java.time.format.DateTimeFormatter.ofPattern("h:mm a"));
	    }
	
	    task.setName(name);
	
	    task.setAddress(formattedTime != null ? formattedTime : "");
	
	    task.setNotes(notes);
	
	    dailyTasks.add(task);
	
	    return "redirect:/recurringtasks/";
	}

	@PostMapping("/addWeekly")
	public String addWeeklyTask(@RequestParam String name,
	                           @RequestParam(required = false) List<String> days,
	                           @RequestParam(required = false) String time,
	                           @RequestParam String address,
	                           @RequestParam String notes)
	{
	    TaskModel task = new TaskModel();
	
	    String dayString = (days != null) ? String.join(", ", days) : "";
	
	    String formattedTime = null;
	    if (time != null && !time.trim().isEmpty()) {
	        formattedTime = java.time.LocalTime.parse(time)
	                .format(java.time.format.DateTimeFormatter.ofPattern("h:mm a"));
	    }
	
	    task.setName(name);
	
	    task.setAddress(dayString);
	
	    if (formattedTime != null) {
	        task.setNotes("Time: " + formattedTime + (notes.isEmpty() ? "" : " | " + notes));
	    } else {
	        task.setNotes(notes);
	    }
	
	    weeklyTasks.add(task);
	
	    return "redirect:/recurringtasks/";
	}

	@PostMapping("/addMonthly")
	public String addMonthlyTask(@RequestParam String name,
	                            @RequestParam int dayOfMonth,
	                            @RequestParam(required = false) String time,
	                            @RequestParam String address,
	                            @RequestParam String notes)
	{
	    TaskModel task = new TaskModel();
	
	    String formattedTime = null;
	    if (time != null && !time.trim().isEmpty()) {
	        formattedTime = java.time.LocalTime.parse(time)
	                .format(java.time.format.DateTimeFormatter.ofPattern("h:mm a"));
	    }
	
	    task.setName(name);
	
	    task.setAddress(String.valueOf(dayOfMonth));
	
	    if (formattedTime != null) {
	        task.setNotes("Time: " + formattedTime + (notes.isEmpty() ? "" : " | " + notes));
	    } else {
	        task.setNotes(notes);
	    }
	
	    monthlyTasks.add(task);
	
	    return "redirect:/recurringtasks/";
	}
}
