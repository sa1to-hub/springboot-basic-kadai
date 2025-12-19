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

    @GetMapping("/form")
    public String showForm(@ModelAttribute ContactForm contactForm) {
        return "contactFormView";
    }

    @PostMapping("/confirm")
    public String confirm(
            @Valid @ModelAttribute ContactForm contactForm,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {

            // 入力値を保持
            redirectAttributes.addFlashAttribute("contactForm", contactForm);

            // バリデーション結果を保持（★文字列で渡す）
            redirectAttributes.addFlashAttribute(
                    "org.springframework.validation.BindingResult.contactForm",
                    bindingResult
            );

            return "redirect:/form";
        }

        return "confirmView";
    }
}

