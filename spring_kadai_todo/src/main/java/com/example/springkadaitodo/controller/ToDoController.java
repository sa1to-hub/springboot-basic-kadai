package com.example.springkadaitodo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.springkadaitodo.entity.ToDo;
import com.example.springkadaitodo.service.ToDoService;

@Controller
public class ToDoController {

    private final ToDoService toDoService;

    public ToDoController(ToDoService toDoService) {
        this.toDoService = toDoService;
    }

    // 一覧表示
    @GetMapping("/todo")
    public String index(Model model) {
        model.addAttribute("todoList", toDoService.getAll());
        return "todoView";
    }

    // 新規登録フォーム表示
    @GetMapping("/form")
    public String form(Model model) {
        model.addAttribute("todo", new ToDo());
        return "form";
    }

    // 新規登録
    @PostMapping("/add")
    public String add(@ModelAttribute ToDo todo) {
        toDoService.save(todo);
        return "redirect:/";
    }

    // 編集フォーム表示
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("todo", toDoService.getById(id));
        return "form";
    }

    // 更新
    @PostMapping("/update")
    public String update(@ModelAttribute ToDo todo) {
        toDoService.save(todo);
        return "redirect:/";
    }

    // 削除
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        toDoService.delete(id);
        return "redirect:/";
    }
}
