package com.example.springkadaiform.controller;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.springkadaiform.form.ContactForm;

import jakarta.validation.Valid;

@Controller
public class ContactFormController {

    // フォーム表示
    @GetMapping("/form")
    public String showForm(@ModelAttribute ContactForm contactForm) {
        return "contactFormView";
    }

    // バリデーション判定
    @PostMapping("/check")
    public String check(
            @Valid @ModelAttribute ContactForm contactForm,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("contactForm", contactForm);
            redirectAttributes.addFlashAttribute(
                    "org.springframework.validation.BindingResult.contactForm",
                    bindingResult
            );
            return "redirect:/form";
        }

        // OK → /confirmへリダイレクト（入力値を渡す）
        redirectAttributes.addFlashAttribute("contactForm", contactForm);
        return "redirect:/confirm";
    }

    // 確認画面表示（表示用URL）
    @GetMapping("/confirm")
    public String showConfirm(@ModelAttribute("contactForm") ContactForm contactForm) {
        return "confirmView";
    }
}

