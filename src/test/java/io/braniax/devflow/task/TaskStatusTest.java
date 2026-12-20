package io.braniax.devflow.task;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class TaskStatusTest {
 @Test void exposesExpectedWorkflowStates(){
  assertArrayEquals(new TaskStatus[]{TaskStatus.TODO,TaskStatus.IN_PROGRESS,TaskStatus.BLOCKED,TaskStatus.DONE},TaskStatus.values());
 }
}