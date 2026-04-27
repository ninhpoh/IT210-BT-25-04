package com.medisoft.bt2504.controller;

import com.medisoft.bt2504.model.dto.TodoDTO;
import com.medisoft.bt2504.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/todos")
public class TodoController {
    @Autowired
    private TodoService todoService;

    @GetMapping
    public String showTodos(Model model) {
        model.addAttribute("todos", todoService.getAllTodos());
        return "todo";
    }

    @GetMapping("/add")
    public String addTodo(Model model) {
        model.addAttribute("todoDTO",new TodoDTO());
        return "add-todo";
    }

    @PostMapping("/add")
    public String saveTodo(@Valid @ModelAttribute("todoDTO") TodoDTO todoDTO,
                           BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "add-todo";
        }
        todoService.saveTodo(todoDTO);
        return "redirect:/todos";
    }
}
