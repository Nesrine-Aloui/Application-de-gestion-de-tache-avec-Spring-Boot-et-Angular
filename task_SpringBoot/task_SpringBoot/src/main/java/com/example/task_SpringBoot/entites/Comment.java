package com.example.task_SpringBoot.entites;

import com.example.task_SpringBoot.dto.CommentDTO;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.Date;

@Entity

public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String content;
    private Date createdAt;
    @ManyToOne(fetch=FetchType.LAZY , optional = false )
    @JoinColumn(name="user_id",nullable=false)
    @OnDelete(action= OnDeleteAction.CASCADE)
    @JsonIgnore
    private User user;
    @ManyToOne(fetch=FetchType.LAZY , optional = false )
    @JoinColumn(name="task_id",nullable=false)
    @OnDelete(action= OnDeleteAction.CASCADE)
    @JsonIgnore
    private Task task;

    public void setId(long id) {
            this.id = id;
    }
    public void setContent(String content) {
        this.content = content;
    }
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
    public void setUser(User user) {
        this.user = user;
    }
    public void setTask(Task task) {
        this.task = task;
    }
    public long getId() {
        return id;
    }
    public String getContent() {
        return content;
    }
    public Date getCreatedAt() {
        return createdAt;
    }
    public User getUser() {
        return user;
    }
    public Task getTask() {
        return task;
    }
    public CommentDTO getCommentDTO(){
        CommentDTO commentDTO = new CommentDTO();
        commentDTO.setId(id);
        commentDTO.setContent(content);
        commentDTO.setCreatedAt(createdAt);
        commentDTO.setTaskId(task.getId());
        commentDTO.setPostedBy(user.getName());
        return commentDTO;
    }
}
