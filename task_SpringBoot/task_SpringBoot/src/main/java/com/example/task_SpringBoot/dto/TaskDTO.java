package com.example.task_SpringBoot.dto;

import com.example.task_SpringBoot.enums.TaskStatus;
import lombok.Data;

import java.util.Date;

@Data
public class TaskDTO {
    private long id;
    private String title;
    private String description;
    private String priority;
    private TaskStatus taskStatus;
    private Date dueDate;
    private long employeeId;
    private String employeeName;

    public void setEmployeeId(long employeeId) {
        this.employeeId = employeeId;
    }
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
    public long getEmployeeId() {
        return employeeId;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
    public Date getDueDate() {
        return dueDate;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getTitle() {
        return title;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getDescription() {
        return description;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }
    public String getPriority() {
        return priority;
    }
    public void setTaskStatus(TaskStatus taskstatus) {
        this.taskStatus = taskstatus;
    }
    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    public void setId(long id) {
        this.id = id;
    }
    public long getId() {
        return id;
    }
}

