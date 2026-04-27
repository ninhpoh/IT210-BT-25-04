package com.medisoft.bt2504.controller;

import com.medisoft.bt2504.model.dto.TodoDTO;
import com.medisoft.bt2504.model.entity.Todo;
import com.medisoft.bt2504.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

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

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Todo todo = todoService.getTodoById(id);
        TodoDTO dto = TodoDTO.builder()
                .id(todo.getId())
                .content(todo.getContent())
                .dueDate(todo.getDueDate())
                .status(todo.getStatus())
                .priority(todo.getPriority())
                .build();
        model.addAttribute("todoDTO", dto);
        return "edit-todo";
    }

    @PostMapping("/edit/{id}")
    public String updateTodo(@PathVariable Long id,
                             @Valid @ModelAttribute("todoDTO") TodoDTO todoDTO,
                             BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "edit-todo";
        }
        todoService.updateTodo(id, todoDTO);
        return "redirect:/todos";
    }

    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
        return "redirect:/todos";
    }

}
