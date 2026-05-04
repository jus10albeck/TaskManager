package com.gcu.model;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;

public class TaskModel 
{
	@NotNull(message="This is a required field")
	private String name;
	
	private LocalDateTime dateTime;
	
	private String address;
	
	private String notes;
	
	private boolean isCompleted;
	
	public String getName() 
	{
		return name;
	}
	
	public void setName(String name) 
	{
		this.name = name;
	}
	
	public LocalDateTime getDateTime() 
	{
		return dateTime;
	}
	
	public void setDateTime(LocalDateTime dateTime) 
	{
		this.dateTime = dateTime;
	}
	
	public String getAddress() 
	{
		return address;
	}
	
	public void setAddress(String address) 
	{
		this.address = address;
	}
	
	public String getNotes() 
	{
		return notes;
	}
	
	public void setNotes(String notes) 
	{
		this.notes = notes;
	}

	public boolean isCompleted() 
	{
		return isCompleted;
	}

	public void setCompleted(boolean isCompleted) 
	{
		this.isCompleted = isCompleted;
	}
}
