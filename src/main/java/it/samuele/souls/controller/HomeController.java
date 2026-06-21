package it.samuele.souls.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "home"; 
    }
    
    @GetMapping("/compendium")
    public String compendium() {
        return "compendium";
    }
}
