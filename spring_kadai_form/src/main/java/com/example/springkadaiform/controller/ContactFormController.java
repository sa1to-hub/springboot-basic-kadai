package com.example.springkadaiform.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.springkadaiform.form.ContactForm;

import jakarta.validation.Valid;

@Controller
public class ContactFormController {

    // GET: フォーム表示（表示は必ずここ）
    @GetMapping("/form")
    public String showForm(@ModelAttribute("contactForm") ContactForm contactForm) {
        return "contactFormView";
    }

    // POST: バリデーション判定（URLを分けるのがポイント）
    @PostMapping("/form/confirm")
    public String submitForm(
            @Valid @ModelAttribute("contactForm") ContactForm contactForm,
            BindingResult bindingResult,
            Model model,
            RedirectAttributes redirectAttributes) {

        // NGなら元フォームへリダイレクト
        if (bindingResult.hasErrors()) {

            // 入力値をフラッシュで持ち回る
            redirectAttributes.addFlashAttribute("contactForm", contactForm);

            // エラー情報もフラッシュで持ち回る（キー名が超重要）
            redirectAttributes.addFlashAttribute(
                "org.springframework.validation.BindingResult.contactForm",
                bindingResult
            );

            return "redirect:/form";
        }

        // OKなら確認画面（ビュー表示でOK）
        model.addAttribute("contactForm", contactForm);
        return "confirmView";
    }
}

