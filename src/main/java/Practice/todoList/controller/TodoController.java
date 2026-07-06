package Practice.todoList.controller;

import Practice.todoList.entity.Todo;
import Practice.todoList.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class TodoController {


    @Autowired
    private TodoService service;

    @PostMapping
    public Todo addTask(@RequestBody Todo todo)
    {
        return service.addTask(todo);
    }
    @GetMapping
    public List<Todo> getAllTasks()
    {
        return service.getAllTasks();
    }

    @GetMapping("/{id}")
    public Todo getTask(@PathVariable int id)
    {
        return service.getTaskById(id);
    }

    @PutMapping("/{id}")
    public Todo updateTask(@PathVariable int id,@RequestBody Todo todo)
    {
        return service.updateTask(id,todo);
    }

    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable int id)
    {
        service.deleteTask(id);
        return "Deleted Successfully";
    }

}
