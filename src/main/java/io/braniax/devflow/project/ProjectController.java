package io.braniax.devflow.project;
import io.braniax.devflow.api.ApiDtos.*;
import io.braniax.devflow.common.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;
@RestController @RequestMapping("/api/projects")
public class ProjectController {
 private final ProjectRepository projects;
 public ProjectController(ProjectRepository projects){this.projects=projects;}
 @PostMapping @ResponseStatus(HttpStatus.CREATED)
 public ProjectResponse create(@Valid @RequestBody CreateProjectRequest request){return ProjectResponse.from(projects.save(new Project(request.name().trim(),request.description())));}
 @GetMapping public List<ProjectResponse> list(){return projects.findAll().stream().map(ProjectResponse::from).toList();}
 @GetMapping("/{id}") public ProjectResponse get(@PathVariable UUID id){return projects.findById(id).map(ProjectResponse::from).orElseThrow(()->new ResourceNotFoundException("Project not found: "+id));}
}