package it.samuele.souls.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import it.samuele.souls.model.TradeMessage;
import it.samuele.souls.model.User;
import it.samuele.souls.service.TradeMessageService;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import it.samuele.souls.model.TradePost;
import it.samuele.souls.service.TradePostService;
@Controller
public class TradeMessageController {

    private final TradeMessageService tradeMessageService;
    private final TradePostService tradePostService;
    
    public TradeMessageController(
            TradeMessageService tradeMessageService,
            TradePostService tradePostService) {
        this.tradeMessageService = tradeMessageService;
        this.tradePostService = tradePostService;
    }

    @GetMapping("/messages")
    public String getMessages(Model model, HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login";
        }

        List<TradeMessage> messages = tradeMessageService.findByUser(loggedUser);

        model.addAttribute("messages", messages);

        return "messages";
    }
    
    @GetMapping("/trades/{id}/messages")
    public String getTradeConversation(
            @PathVariable Long id,
            Model model,
            HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login";
        }

        TradePost trade = tradePostService.findById(id);

        List<TradeMessage> messages =
                tradeMessageService.findByTradePostOrdered(trade);

        model.addAttribute("trade", trade);
        model.addAttribute("messages", messages);
        model.addAttribute("loggedUser", loggedUser);

        return "trade_messages";
    }
    
    @PostMapping("/trades/{id}/messages")
    public String replyToConversation(
            @PathVariable Long id,
            @RequestParam String content,
            HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login";
        }

        TradePost trade = tradePostService.findById(id);

        User receiver;

        if (loggedUser.getId().equals(trade.getAuthor().getId())) {
            List<TradeMessage> messages = tradeMessageService.findByTradePostOrdered(trade);

            receiver = messages.stream()
                    .filter(m -> !m.getSender().getId().equals(loggedUser.getId()))
                    .map(m -> m.getSender())
                    .findFirst()
                    .orElse(null);

            if (receiver == null) {
                return "redirect:/trades/" + id + "/messages";
            }
        } else {
            receiver = trade.getAuthor();
        }

        TradeMessage message = new TradeMessage();
        message.setSender(loggedUser);
        message.setReceiver(receiver);
        message.setTradePost(trade);
        message.setContent(content);
        message.setCreatedAt(LocalDateTime.now());

        tradeMessageService.save(message);

        return "redirect:/trades/" + id + "/messages";
    }
}