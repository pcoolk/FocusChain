// in TaskService.java

package org.prashant.focuschain.service;

// FIX: Changed to Spring's @Transactional for better integration with the Spring ecosystem.
import org.springframework.transaction.annotation.Transactional;
import org.prashant.focuschain.model.Task;
import org.prashant.focuschain.model.User;
import org.prashant.focuschain.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    // FIX: Added a new method to keep repository logic out of the controller.
    public List<Task> findTodaysTasksForUser(User user) {
        return taskRepository.findByUserAndDate(user, LocalDate.now());
    }

    @Transactional
    public void createDailyChain(List<String> taskTitles, User user){
        List<Task> tasksToSave = new ArrayList<>();
        for (int i = 0; i < taskTitles.size(); i++) {
            Task task = new Task();
            task.setTitle(taskTitles.get(i));
            task.setUser(user);
            task.setDate(LocalDate.now());
            task.setSequenceOrder(i);
            // FIX: Accessing the enum correctly via the Task class
            task.setStatus(i==0? Task.TaskStatus.ACTIVE : Task.TaskStatus.LOCKED);
            tasksToSave.add(task);
        }
        taskRepository.saveAll(tasksToSave);
    }

    @Transactional
    public void completeTask(Long taskId, User user){
        Task completedTask = taskRepository.findById(taskId)
                .orElseThrow(() -> new IllegalStateException("Task not found"));

        if(!completedTask.getUser().getId().equals(user.getId()) || completedTask.getStatus() != Task.TaskStatus.ACTIVE){
            throw new IllegalStateException("this task cannot be completed now");
        }
        completedTask.setStatus(Task.TaskStatus.COMPLETED);
        taskRepository.save(completedTask);

        int nextSequence = completedTask.getSequenceOrder() +1;
        taskRepository.findByUserAndDateAndSequenceOrder(user, completedTask.getDate(), nextSequence)
                .ifPresent(nextTask -> {
                    nextTask.setStatus(Task.TaskStatus.ACTIVE);
                    taskRepository.save(nextTask);
                });
    }
}