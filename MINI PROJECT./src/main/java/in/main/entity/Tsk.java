package in.main.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Tsk {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    private TskPriority priority;

    @Enumerated(EnumType.STRING)
    private TskStatus status;

    public Tsk() {
    }

    public Tsk(String title, LocalDate dueDate,
                TskPriority priority, TskStatus status) {

        this.title = title;
        this.dueDate = dueDate;
        this.priority = priority;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public TskPriority getPriority() {
        return priority;
    }

    public void setPriority(TskPriority priority) {
        this.priority = priority;
    }

    public TskStatus getStatus() {
        return status;
    }

    public void setStatus(TskStatus status) {
        this.status = status;
    }
}
