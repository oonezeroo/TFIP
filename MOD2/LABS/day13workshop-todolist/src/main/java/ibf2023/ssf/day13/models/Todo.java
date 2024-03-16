package ibf2023.ssf.day13.models;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;


public class Todo {
    @NotEmpty(message = "You must insert a task")
    private String task;

    @Min(value = 1, message = "min is 1")
    @Max(value = 5, message = "max is 5")
    @NotNull
    private int priority;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @NotNull(message = "Please choose a date")
    @FutureOrPresent(message = "Due date must be in the future")
    private LocalDate duedate;

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public LocalDate getDuedate() {
        return duedate;
    }

    public void setDuedate(LocalDate duedate) {
        this.duedate = duedate;
    }

    @Override
    public String toString() {
        return "Todo [task=" + task + ", priority=" + priority + ", duedate=" + duedate + "]";
    }

    
    
}
