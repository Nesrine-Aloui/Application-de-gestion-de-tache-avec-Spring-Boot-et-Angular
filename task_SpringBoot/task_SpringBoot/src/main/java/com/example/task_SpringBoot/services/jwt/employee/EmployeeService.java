package com.example.task_SpringBoot.services.jwt.employee;

import com.example.task_SpringBoot.dto.CommentDTO;
import com.example.task_SpringBoot.dto.TaskDTO;

import java.util.List;

public interface EmployeeService {
    List<TaskDTO> getTasksByUserId();
    TaskDTO updateTask(long id,String status);
    TaskDTO getTaskById(long id);
    CommentDTO createComment(long taskId, String content);
    List<CommentDTO> getCommentsByTaskId(Long taskId);
}
