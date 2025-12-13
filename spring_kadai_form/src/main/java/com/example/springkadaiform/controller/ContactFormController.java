package com.example.springkadaiform.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.springkadaiform.form.ContactForm;

import jakarta.validation.Valid;

@Controller
public class ContactFormController {

    // フォーム初期表示
    @GetMapping("/form")
    public String showForm(ContactForm contactForm) {
        return "contactFormView";
    }

    // 送信ボタン押したとき
    @PostMapping("/form")
    public String submitForm(
            @Valid ContactForm contactForm,
            BindingResult bindingResult,
            Model model) {

        // バリデーションエラーがある場合 → 元のフォームに戻す
        if (bindingResult.hasErrors()) {
            return "contactFormView";
        }

        // 問題なし → 確認画面へ
        model.addAttribute("contactForm", contactForm);
        return "confirmView";
    }
}
