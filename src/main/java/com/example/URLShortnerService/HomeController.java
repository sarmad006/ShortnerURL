package com.example.URLShortnerService;

import com.example.URLShortnerService.Entity.ShortenerURL;
import com.example.URLShortnerService.Service.URLShortenerService;
import com.example.URLShortnerService.dto.ShortURLRequest;
import com.example.URLShortnerService.dto.ShortURLResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@Controller
public class HomeController {

    @Autowired
    private URLShortenerService urlService;

    @GetMapping(value = "/")
    public String showForm(ShortURLRequest request) {
        return "index"; // view name for form
    }

    @PostMapping(value = "/shorten")
    public String shortenUrl(@Valid ShortURLRequest request, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "index";
        }
        String shortCode = urlService.createShortURL(request.getUrl());
        ShortURLResponse response = new ShortURLResponse();
        response.setShortCode(shortCode);
        response.setOriginalURL(request.getUrl());
        response.setShortURL("http://localhost:8081/" + shortCode);
        // fetch entity for createdAt and expiresAt if needed
        ShortenerURL entity = urlService.findByShortCode(shortCode).orElse(null);
        if (entity != null) {
            response.setCreatedAt(entity.getCreatedAt());
            response.setExpiresAt(entity.getExpiresAt());
        }
        model.addAttribute("result", response);
        return "result"; // view to display result
    }

    @GetMapping("/{shortCode}")
    public String redirect(@PathVariable String shortCode) {
        String original = urlService.getOriginalURL(shortCode);
        if (original != null) {
            return "redirect:" + original;
        }
        return "redirect:/"; // fallback
    }
}