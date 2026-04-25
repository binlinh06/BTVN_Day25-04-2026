package org.example.it210_hw_day2504.controller;

import jakarta.validation.Valid;
import org.example.it210_hw_day2504.Repository.TodoRepository;
import org.example.it210_hw_day2504.model.Todo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TodoController {
    @Autowired
    private TodoRepository todoRepository;
    @GetMapping
    public String listTodo(Model model){
        model.addAttribute("todos", todoRepository.findAll());
        return "todo-list";
    }
    @GetMapping("/add")
    public String addTodo(Model model){
        model.addAttribute("todo",new Todo());
        return "todo-form";
    }
    @PostMapping("/handle-submit")
    public String submitTodo(
            @Valid @ModelAttribute(name = "todo") Todo todo,
            BindingResult result,
            Model model
    ){
        if (result.hasErrors()){
            return "todo-form";
        }
        todoRepository.save(todo);
        return "redirect:/";
    }
}
