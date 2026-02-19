package dev.codeio.helloworld;

import dev.codeio.helloworld.models.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/v1/todo")
public class todoController {
    private TodoService todoService;

    @Autowired
    public void setTodoService(TodoService todoService) {
        this.todoService = todoService;
    }

   /* @GetMapping("/get")
    String sayTodo(){
        return "Todo";
    }*/

    /* @GetMapping("")
    String saytodobyidparam(@RequestParam("todoid") long id){
        return "todo By id " + id;
    }*/


    @GetMapping("/{id}")
    ResponseEntity<Todo> gettodobyid(@PathVariable long id){
        return new ResponseEntity<>(todoService.getTodoById(id), HttpStatus.OK);
    }

    @GetMapping
    ResponseEntity<List <Todo>> getall(){
        return new ResponseEntity<List <Todo>>(todoService.getall(), HttpStatus.OK);
    }

    @PostMapping("create")
    ResponseEntity<Todo> createuser(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.createTodo(todo), HttpStatus.CREATED);
    }

    @PutMapping
    ResponseEntity<Todo> updateTodo(@RequestBody Todo todo){
        return new ResponseEntity<>(todoService.updateTodo(todo), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    void deleteTodo(@PathVariable long id){
        todoService.deleteTodo(id);
    }

    @DeleteMapping
    void deleteAllTodo(@RequestBody Todo todo){
        todoService.deleteAllTodo(todo);
    }








}
