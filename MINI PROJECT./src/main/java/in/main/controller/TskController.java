package in.main.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import in.main.entity.TskPriority;
import in.main.entity.TskStatus;
import in.main.service.TskService;

@Controller
public class TskController {

	 private final TskService serv;

	    public TskController(TskService serv) {
	        this.serv = serv;
	    }

	    // DISPLAY TASKS
	    @GetMapping("/")
	    public String index(Model model) {

	        model.addAttribute("tasks", serv.getAllTasks());

	        return "index";
	    }

	    // CREATE TASK
	    @PostMapping("/tasks")
	    public String createTask(
	            @RequestParam String title,
	            @RequestParam(required = false) LocalDate dueDate,
	            @RequestParam(defaultValue = "MEDIUM")
	            TskPriority priority, RedirectAttributes redirect) {

	        try {
	            serv.createTask(title, dueDate, priority);
	            redirect.addFlashAttribute("SuccessMessage", "Task added successfully!");

	        } catch (IllegalArgumentException e) {
	            redirect.addFlashAttribute("ErrorMessage", e.getMessage());
	        }
	        return "redirect:/";
	    }

	    // UPDATE STATUS
	    @PostMapping("/tasks/{id}/status")
	    public String updateStatus(
	            @PathVariable Long id,
	            @RequestParam TskStatus status) {

	        serv.updateStatus(id, status);

	        return "redirect:/";
	    }

	    // DELETE TASK
	    @PostMapping("/tasks/{id}/delete")
	    public String deleteTask(@PathVariable Long id) {

	        serv.deleteTask(id);

	        return "redirect:/";
	    }
}
