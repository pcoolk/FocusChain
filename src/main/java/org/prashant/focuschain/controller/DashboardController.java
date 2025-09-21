// in DashboardController.java

package org.prashant.focuschain.controller;

import org.prashant.focuschain.model.Task;
import org.prashant.focuschain.model.User;
import org.prashant.focuschain.service.QuestService;
import org.prashant.focuschain.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class DashboardController {
    @Autowired private QuestService questService;
    @Autowired private TaskService taskService;
    // FIX: Removed the direct injection of TaskRepository.

    @GetMapping("/")
    public String dashboard(Model model, @AuthenticationPrincipal User user){
        questService.getActiveQuestForUser(user).ifPresent(quest ->
                model.addAttribute("activeQuest", quest)
        );
        // FIX: Call the service layer to get tasks, not the repository.
        List<Task> todaysTasks = taskService.findTodaysTasksForUser(user);
        model.addAttribute("todaysTasks", todaysTasks);
        return "dashboard";
    }

    // FIX: Changed from @GetMapping to @PostMapping. GET requests should not change data.
    @PostMapping("/quests")
    public String createQuest(@RequestParam String title, @AuthenticationPrincipal User user){
        questService.createQuest(title, LocalDate.now().plusMonths(3), user);
        return "redirect:/";
    }

    @GetMapping("/plan")
    public String showPlanDayPage(){
        return "plan-day";
    }

    @PostMapping("/tasks/chain")
    public String createChain(@RequestParam List<String> taskTitles, @AuthenticationPrincipal User user){
        taskService.createDailyChain(taskTitles, user);
        return "redirect:/";
    }

    @PostMapping("/tasks/{id}/complete")
    public String completeTask(@PathVariable Long id, @AuthenticationPrincipal User user){
        taskService.completeTask(id, user);
        return "redirect:/";
    }
}