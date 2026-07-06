package Practice.todoList.service;

import Practice.todoList.entity.Todo;
import Practice.todoList.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    @Autowired
    private TodoRepository repository;

    public Todo addTask(Todo todo)
    {
        return repository.save(todo);
    }

    public List<Todo> getAllTasks()
    {
        return repository.findAll();
    }

    public Todo getTaskById(int id)
    {
       return repository.findById(id).orElse(null);
    }

    public Todo updateTask(Integer id, Todo todo) {

        Todo existing = repository.findById(id).orElse(null);

        if(existing != null) {
            existing.setTask(todo.getTask());
            existing.setCompleted(todo.isCompleted());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteTask(int id)
    {
        repository.deleteById(id);
    }
}
