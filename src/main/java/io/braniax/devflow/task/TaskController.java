package io.braniax.devflow.task;
import io.braniax.devflow.api.ApiDtos.*;
import io.braniax.devflow.common.ResourceNotFoundException;
import io.braniax.devflow.project.ProjectRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
@RestController
public class TaskController {
 private final TaskRepository tasks; private final ProjectRepository projects;
 public TaskController(TaskRepository tasks,ProjectRepository projects){this.tasks=tasks;this.projects=projects;}
 @PostMapping("/api/projects/{projectId}/tasks") @ResponseStatus(HttpStatus.CREATED)
 public TaskResponse create(@PathVariable UUID projectId,@Valid @RequestBody CreateTaskRequest request){
  var project=projects.findById(projectId).orElseThrow(()->new ResourceNotFoundException("Project not found: "+projectId));
  return TaskResponse.from(tasks.save(new Task(request.title().trim(),request.description(),project)));
 }
 @GetMapping("/api/projects/{projectId}/tasks")
 public List<TaskResponse> list(@PathVariable UUID projectId){
  if(!projects.existsById(projectId))throw new ResourceNotFoundException("Project not found: "+projectId);
  return tasks.findAllByProject_IdOrderByCreatedAtDesc(projectId).stream().map(TaskResponse::from).toList();
 }
 @PatchMapping("/api/tasks/{id}")
 public TaskResponse update(@PathVariable UUID id,@Valid @RequestBody UpdateTaskRequest request){
  var task=tasks.findById(id).orElseThrow(()->new ResourceNotFoundException("Task not found: "+id));
  task.update(request.title(),request.description(),request.status()); return TaskResponse.from(tasks.save(task));
 }
 @DeleteMapping("/api/tasks/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
 public void delete(@PathVariable UUID id){if(!tasks.existsById(id))throw new ResourceNotFoundException("Task not found: "+id);tasks.deleteById(id);}
}