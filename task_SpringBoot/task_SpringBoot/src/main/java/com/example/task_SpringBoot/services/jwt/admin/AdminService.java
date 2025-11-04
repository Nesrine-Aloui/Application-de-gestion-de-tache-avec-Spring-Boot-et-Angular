package com.example.task_SpringBoot.services.jwt.admin;

import com.example.task_SpringBoot.dto.CommentDTO;
import com.example.task_SpringBoot.dto.TaskDTO;
import com.example.task_SpringBoot.dto.UserDto;

import java.util.List;

public interface AdminService {
    List<UserDto>getUsers();
    TaskDTO createTask (TaskDTO taskDTO);
    List<TaskDTO>getAllTasks();
    void deleteTask(long id);
    TaskDTO updateTask(long id, TaskDTO taskDTO);
    List<TaskDTO>searchTaskByTitle(String title);
    TaskDTO getTaskById(long id);
    CommentDTO createComment(long taskId, String content);
    List<CommentDTO> getCommentsByTaskId(Long taskId);
}
