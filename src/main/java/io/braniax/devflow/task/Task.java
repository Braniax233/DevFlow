package io.braniax.devflow.task;
import io.braniax.devflow.project.Project;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
@Entity @Table(name="tasks",indexes=@Index(name="idx_task_project",columnList="project_id"))
public class Task {
 @Id @GeneratedValue(strategy=GenerationType.UUID) private UUID id;
 @Column(nullable=false,length=160) private String title;
 @Column(length=2000) private String description;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=20) private TaskStatus status=TaskStatus.TODO;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="project_id",nullable=false) private Project project;
 @Column(nullable=false,updatable=false) private Instant createdAt;
 @Column(nullable=false) private Instant updatedAt;
 protected Task(){}
 public Task(String title,String description,Project project){this.title=title;this.description=description;this.project=project;}
 @PrePersist void onCreate(){createdAt=updatedAt=Instant.now();}
 @PreUpdate void onUpdate(){updatedAt=Instant.now();}
 public void update(String title,String description,TaskStatus status){if(title!=null)this.title=title;if(description!=null)this.description=description;if(status!=null)this.status=status;}
 public UUID getId(){return id;} public String getTitle(){return title;} public String getDescription(){return description;}
 public TaskStatus getStatus(){return status;} public UUID getProjectId(){return project.getId();}
 public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;}
}