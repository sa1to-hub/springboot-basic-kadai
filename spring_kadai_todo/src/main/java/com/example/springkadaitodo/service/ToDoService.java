package com.example.springkadaitodo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springkadaitodo.entity.ToDo;
import com.example.springkadaitodo.repository.ToDoRepository;

@Service
public class ToDoService {

    private final ToDoRepository toDoRepository;

    public ToDoService(ToDoRepository toDoRepository) {
        this.toDoRepository = toDoRepository;
    }

    // 全件取得
    public List<ToDo> getAll() {
        return toDoRepository.findAll();
    }

    // 登録
    public void save(ToDo todo) {
        toDoRepository.save(todo);
    }

    // 1件取得（編集画面で使う）
    public ToDo getById(Integer id) {
        return toDoRepository.findById(id).orElse(null);
    }

    // 削除
    public void delete(Integer id) {
        toDoRepository.deleteById(id);
    }
}
