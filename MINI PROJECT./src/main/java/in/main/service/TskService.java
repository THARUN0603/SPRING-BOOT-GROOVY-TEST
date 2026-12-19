package in.main.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.main.entity.Tsk;
import in.main.entity.TskPriority;
import in.main.entity.TskStatus;
import in.main.repo.TskRepository;

@Service
public class TskService {

	 private final TskRepository repo;

	    public TskService(TskRepository repository) {
	        this.repo = repository;
	    }

	    // CREATE
	    public Tsk createTask(String title,LocalDate dueDate,TskPriority priority) {

	        if (title == null || title.isBlank()) {
	            throw new IllegalArgumentException("Task title is required");
	        }

	        Tsk task = new Tsk(
	                title.trim(),
	                dueDate,priority == null ? TskPriority.MEDIUM : priority,TskStatus.TODO);
	        return repo.save(task);
	    }

	    // READ
	    @Transactional(readOnly = true)
	    public List<Tsk> getAllTasks() {
	        return repo.findAll();
	    }

	    // UPDATE
	    public Tsk updateStatus(Long id, TskStatus status) {

	        Tsk task = repo.findById(id).orElseThrow(() ->
	                        new IllegalArgumentException("Task not found: " + id));

	        task.setStatus(status);
	        return repo.save(task);
	    }

	    // DELETE
	    public void deleteTask(Long id) {

	        if (!repo.existsById(id)) {
	            throw new IllegalArgumentException("Task not found: " + id);
	        }
	        repo.deleteById(id);
	    }
}
