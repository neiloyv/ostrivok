package com.ostrovok.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PublicPageController {

    @GetMapping("/")
    public String indexPage() {
        return "news";
    }

    @GetMapping("/news")
    public String newsPage() {
        return "news";
    }

    @GetMapping("/gallery")
    public String galleryPage() {
        return "gallery";
    }

    @GetMapping("/teachers")
    public String teachersPage() {
        return "teachers";
    }

    @GetMapping("/classes")
    public String classesPage() {
        return "classes";
    }

    @GetMapping("/about")
    public String aboutPage() {
        return "about";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }
}
