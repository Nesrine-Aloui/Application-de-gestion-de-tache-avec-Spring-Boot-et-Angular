package com.example.task_SpringBoot.services.jwt.employee;
import com.example.task_SpringBoot.dto.CommentDTO;
import com.example.task_SpringBoot.dto.TaskDTO;
import com.example.task_SpringBoot.entites.Comment;
import com.example.task_SpringBoot.entites.Task;
import com.example.task_SpringBoot.entites.User;
import com.example.task_SpringBoot.enums.TaskStatus;
import com.example.task_SpringBoot.repositories.CommentRepository;
import com.example.task_SpringBoot.repositories.TaskRepository;
import com.example.task_SpringBoot.repositories.UserRepository;
import com.example.task_SpringBoot.utils.JwtUtil;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service

public class EmployeeServiceImpl implements EmployeeService {
    private final TaskRepository taskRepository;
    private final JwtUtil jwtUtil;
    private final CommentRepository commentRepository;
    public EmployeeServiceImpl(TaskRepository taskRepository, JwtUtil jwtUtil,CommentRepository commentRepository) {
        this.taskRepository = taskRepository;
        this.jwtUtil = jwtUtil;
        this.commentRepository = commentRepository;
    }
    public List<TaskDTO> getTasksByUserId() {
        User user = jwtUtil.getLogeedInUser();
        if (user != null) {
            return taskRepository.findByUserId(user.getId()).stream()
                    .sorted(Comparator.comparing(Task::getDueDate).reversed())
                    .map(Task::getTaskDTO)
                    .collect(Collectors.toList());
        }
        throw new EntityNotFoundException("User not found");
    }
    public TaskDTO updateTask(long id,String status){
        Optional<Task> optionalTask=taskRepository.findById(id);
        if(optionalTask.isPresent()){
            Task existingTask=optionalTask.get();
            existingTask.setTaskStatus(mapStatusToTaskStatus(status));
            return taskRepository.save(existingTask).getTaskDTO();

        }
        throw new EntityNotFoundException("Task not found");
    }
    private TaskStatus mapStatusToTaskStatus(String status) {
        if (status == null) return TaskStatus.CANCELLED;
        return switch (status.trim().toUpperCase()) {
            case "INPROGRESS" -> TaskStatus.INPROGRESS;
            case "COMPLETED" -> TaskStatus.COMPLETED;
            case "PENDING" -> TaskStatus.PENDING;
            case "DEFERRED" -> TaskStatus.DEFERRED;
            default -> TaskStatus.CANCELLED;
        };
    }
    public TaskDTO getTaskById(long id){
        Optional<Task> optionalTask = taskRepository.findById(id);
        return optionalTask.map(Task::getTaskDTO).orElse(null);
    }
    public CommentDTO createComment(long taskId, String content){
        Optional<Task> optionalTask= taskRepository.findById(taskId);
        User user= jwtUtil.getLogeedInUser();
        if(optionalTask.isPresent() && user != null) {
            Comment comment = new Comment();
            comment.setContent(content);
            comment.setUser(user);
            comment.setTask(optionalTask.get());
            comment.setCreatedAt(new Date());
            return commentRepository.save(comment).getCommentDTO();
        }
        throw new EntityNotFoundException("User or Task not found");
    }
    public List<CommentDTO> getCommentsByTaskId( Long taskId){
        return commentRepository.findAllByTaskId(taskId).stream().map(Comment::getCommentDTO).collect(Collectors.toList());
    }
}


