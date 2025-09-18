package pavi.project.TodoApplication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import pavi.project.TodoApplication.models.Todo;
import pavi.project.TodoApplication.repository.TodoRepository;

import java.util.List;


@Service
public class TodoService {
    @Autowired
    private TodoRepository todoRepository;

    public Todo createTodo(Todo todo){
        return todoRepository.save(todo);
    }

    public Page<Todo> getTodoPages(int page, int size){
        Pageable pageable= PageRequest.of(page, size);
        return todoRepository.findAll(pageable);
    }

    public Todo getTodo(Long id){
        return todoRepository.findById(id).orElseThrow(() -> new RuntimeException("Id not found"));
    }

    public List<Todo> getAllTodos(){
        return todoRepository.findAll();
    }

    public Todo updateTodo(Todo todo){
        return todoRepository.save(todo);
    }

    public void deleteTodoById(Long id){
        todoRepository.delete(getTodo(id));
    }

    public void deleTodo(Todo todo){
        todoRepository.delete(todo);
    }
}
