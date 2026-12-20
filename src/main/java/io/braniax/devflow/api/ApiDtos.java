package io.braniax.devflow.api;
import io.braniax.devflow.project.Project;
import io.braniax.devflow.task.*;
import jakarta.validation.constraints.*;
import java.time.Instant;
import java.util.UUID;
public final class ApiDtos {
 private ApiDtos(){}
 public record CreateProjectRequest(@NotBlank @Size(max=120) String name,@Size(max=1000) String description){}
 public record ProjectResponse(UUID id,String name,String description,Instant createdAt){
  public static ProjectResponse from(Project p){return new ProjectResponse(p.getId(),p.getName(),p.getDescription(),p.getCreatedAt());}
 }
 public record CreateTaskRequest(@NotBlank @Size(max=160) String title,@Size(max=2000) String description){}
 public record UpdateTaskRequest(@Size(min=1,max=160) String title,@Size(max=2000) String description,TaskStatus status){}
 public record TaskResponse(UUID id,UUID projectId,String title,String description,TaskStatus status,Instant createdAt,Instant updatedAt){
  public static TaskResponse from(Task t){return new TaskResponse(t.getId(),t.getProjectId(),t.getTitle(),t.getDescription(),t.getStatus(),t.getCreatedAt(),t.getUpdatedAt());}
 }
}