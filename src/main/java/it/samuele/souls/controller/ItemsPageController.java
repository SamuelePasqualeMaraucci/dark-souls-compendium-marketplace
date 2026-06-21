package it.samuele.souls.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ItemsPageController {

    @GetMapping("/items_page")
    public String items_page() {
        return "items_page"; 
    }
}
