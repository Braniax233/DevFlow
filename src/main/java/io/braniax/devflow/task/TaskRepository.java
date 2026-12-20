package io.braniax.devflow.task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.UUID;
public interface TaskRepository extends JpaRepository<Task,UUID> {
 List<Task> findAllByProject_IdOrderByCreatedAtDesc(UUID projectId);
}