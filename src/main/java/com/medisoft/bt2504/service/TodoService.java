package com.medisoft.bt2504.service;

import com.medisoft.bt2504.model.dto.TodoDTO;
import com.medisoft.bt2504.model.entity.Todo;
import com.medisoft.bt2504.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> getAllTodos() {
        return todoRepository.findAll();
    }

    public void saveTodo(TodoDTO dto) {
        Todo todo = Todo.builder()
                .content(dto.getContent())
                .dueDate(dto.getDueDate())
                .status(dto.getStatus())
                .priority(dto.getPriority())
                .build();
        todoRepository.save(todo);
    }
}
