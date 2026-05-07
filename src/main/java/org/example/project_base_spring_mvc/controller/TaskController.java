package org.example.project_base_spring_mvc.controller;

import jakarta.validation.Valid;
import org.example.project_base_spring_mvc.model.TaskItem;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
public class TaskController {
    private final List<TaskItem> taskItemList = new ArrayList<>();

    public TaskController() {
        taskItemList.add(
                new TaskItem(
                        "T01",
                        "Làm báo cáo Java",
                        LocalDate.now().plusDays(5),
                        "LOW"
                )
        );

        taskItemList.add(
                new TaskItem(
                        "T02",
                        "Làm báo cáo Python",
                        LocalDate.now().plusDays(7),
                        "HIGH"
                )
        );

        taskItemList.add(
                new TaskItem(
                        "T03",
                        "Làm báo cáo C++",
                        LocalDate.now().plusDays(9),
                        "HIGH"
                )
        );
    }

    @GetMapping({"/tasks", "/"})
    public String showTaskList(Model model) {
        model.addAttribute("tasks", taskItemList);

        return "task-list";
    }

    @GetMapping("/tasks/new")
    public String showForm(Model model) {
        model.addAttribute("taskItem", new TaskItem());

        return "task-form";
    }

    @PostMapping("/tasks/save")
    public String saveTask(@Valid @ModelAttribute("taskItem") TaskItem taskItem, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "task-form";
        }

        taskItem.setId(UUID.randomUUID().toString());

        taskItemList.add(taskItem);

        return "redirect:/tasks";
    }
}
