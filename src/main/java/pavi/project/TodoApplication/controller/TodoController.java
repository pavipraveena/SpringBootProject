package pavi.project.TodoApplication.controller;

import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pavi.project.TodoApplication.service.TodoService;
import pavi.project.TodoApplication.models.Todo;

import java.util.List;

@RestController
@RequestMapping("/api/v1/todo")
@Slf4j
public class TodoController {
    @Autowired
    private TodoService todoService;

    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Todo Response is successsfull"),
            @ApiResponse(responseCode = "404", description = "Todo not found")
    })
    @GetMapping("/{id}")
    ResponseEntity<Todo> getTodoById(@PathVariable Long id){
        try{
            Todo createdTodo = todoService.getTodo(id);
            return new ResponseEntity<>(createdTodo, HttpStatus.OK);
        }
        catch(RuntimeException exception){
            log.info("Error");
            log.warn("");
            return new ResponseEntity<>( null, HttpStatus.NOT_FOUND );
        }
    }

    @GetMapping("/page")
    ResponseEntity<Page<Todo>> getTodoPages(@RequestParam int page, @RequestParam int size){
        return new ResponseEntity<>(todoService.getTodoPages(page, size), HttpStatus.OK);
    }

    @GetMapping()
    ResponseEntity<List<Todo>> getAllTodos(){
        return new ResponseEntity<>(todoService.getAllTodos(), HttpStatus.OK);
    }

    @PostMapping("/create")
    ResponseEntity<Todo> createTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
       // return name;
    }

    @PutMapping()
    ResponseEntity<Todo> updateTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.updateTodo(todo), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    void deleteTodoById(@PathVariable long id){
        todoService.deleteTodoById(id);
    }
}
