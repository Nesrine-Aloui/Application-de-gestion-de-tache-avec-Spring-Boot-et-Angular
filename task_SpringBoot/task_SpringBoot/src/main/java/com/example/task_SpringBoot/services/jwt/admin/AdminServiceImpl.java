package com.example.task_SpringBoot.services.jwt.admin;

import com.example.task_SpringBoot.dto.CommentDTO;
import com.example.task_SpringBoot.dto.TaskDTO;
import com.example.task_SpringBoot.dto.UserDto;
import com.example.task_SpringBoot.entites.Comment;
import com.example.task_SpringBoot.entites.Task;
import com.example.task_SpringBoot.entites.User;
import com.example.task_SpringBoot.enums.TaskStatus;
import com.example.task_SpringBoot.enums.UserRole;
import com.example.task_SpringBoot.repositories.CommentRepository;
import com.example.task_SpringBoot.repositories.TaskRepository;
import com.example.task_SpringBoot.repositories.UserRepository;
import com.example.task_SpringBoot.utils.JwtUtil;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements AdminService {
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final JwtUtil jwtUtil;
    private final CommentRepository commentRepository;
    public AdminServiceImpl(UserRepository userRepository, TaskRepository taskRepository,JwtUtil jwtUtil,CommentRepository commentRepository) {
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
        this.jwtUtil = jwtUtil;
        this.commentRepository = commentRepository;
    }

    public List<UserDto> getUsers() {
        return userRepository.findAll()
                .stream()//Convertit en Stream pour le traitement
                .filter(user -> user.getRole() == UserRole.EMPLOYEE)
                .map(User::getUserDto)//Convertit chaque User en UserDto
                .collect(Collectors.toList());//Collecte les résultats dans une List
    }

    public TaskDTO createTask(TaskDTO taskDTO) {
        Optional<User> optionalUser = userRepository.findById(taskDTO.getEmployeeId());
        if (optionalUser.isPresent()) {
            Task task = new Task();
            task.setDescription(taskDTO.getDescription());
            task.setTitle(taskDTO.getTitle());
            task.setTaskStatus(TaskStatus.INPROGRESS);
            task.setDueDate(taskDTO.getDueDate());
            task.setPriority(taskDTO.getPriority());
            task.setUser(optionalUser.get());
            return taskRepository.save(task).getTaskDTO();
        }
            return null;
        }
    public List<TaskDTO>getAllTasks(){
        return taskRepository.findAll().stream()
                .sorted(Comparator.comparing(Task::getDueDate)
                        .reversed()).map(Task::getTaskDTO)
                .collect(Collectors.toList());
    }
    public void deleteTask(long id){
        taskRepository.deleteById(id);
    }
    public TaskDTO getTaskById(long id){
        Optional<Task> optionalTask = taskRepository.findById(id);
        return optionalTask.map(Task::getTaskDTO).orElse(null);
    }
    public TaskDTO updateTask(long id, TaskDTO taskDTO){
        Optional<Task> optionalTask = taskRepository.findById(id);
        Optional<User> optionalUser=userRepository.findById(taskDTO.getEmployeeId());
        if(optionalTask.isPresent() && optionalUser.isPresent()) {
            Task existingTask = optionalTask.get();
            existingTask.setDescription(taskDTO.getDescription());
            existingTask.setTitle(taskDTO.getTitle());
            existingTask.setDueDate(taskDTO.getDueDate());
            existingTask.setPriority(taskDTO.getPriority());
            existingTask.setTaskStatus(mapStatusToTaskStatus(String.valueOf(taskDTO.getTaskStatus())));
            existingTask.setUser(optionalUser.get());
            return taskRepository.save(existingTask).getTaskDTO();
        }
        return null;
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
    public List<TaskDTO>searchTaskByTitle(String title){
        return taskRepository.findAllByTitleContaining(title)
                .stream().sorted(Comparator.comparing(Task::getDueDate).reversed()).map(Task::getTaskDTO).collect(Collectors.toList());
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


