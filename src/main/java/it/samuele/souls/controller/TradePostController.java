package it.samuele.souls.controller;

import java.time.LocalDateTime;
import java.util.List;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import it.samuele.souls.model.TradeMessage;
import it.samuele.souls.model.TradePost;
import it.samuele.souls.service.TradePostService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.servlet.http.HttpSession;
import it.samuele.souls.model.User;
import it.samuele.souls.service.AreaService;
import it.samuele.souls.service.TradeMessageService;

@Controller
public class TradePostController {

    private final TradePostService tradePostService;
    private final AreaService areaService;
	private final TradeMessageService tradeMessageService;

    public TradePostController(TradePostService tradePostService, AreaService areaService, TradeMessageService tradeMessageService) {
        this.tradePostService = tradePostService;
        this.areaService = areaService;
        this.tradeMessageService = tradeMessageService;
    }

    @GetMapping("/trades")
    public String getTrades(Model model) {

        List<TradePost> trades = tradePostService.findAll();

        model.addAttribute("trades", trades);

        return "trades";
    }
    
    @GetMapping("/trades/new")
    public String showCreateTradeForm (Model model, HttpSession session) {
    	
    	User loggedUser = (User) session.getAttribute("loggedUser");
    	
    	if (loggedUser == null) return "redirect:/login";
    	
    	model.addAttribute("tradePost", new TradePost());
    	model.addAttribute("areas", areaService.findAll());
    	
    	return "trade_form";
    }
    
    @PostMapping("/trades/new")
    public String createTradePost (@ModelAttribute TradePost tradePost, HttpSession session) {
    	
    	User loggedUser = (User) session.getAttribute("loggedUser");
    	
    	if (loggedUser == null) return "redirect:/login";
    	
    	tradePost.setAuthor(loggedUser);
    	
    	tradePostService.save(tradePost);
    	
    	return "redirect:/trades";
    }
    
    @GetMapping("/trades/{id}")
    public String getTradeDetail (@PathVariable Long id, Model model) {
    	
    	TradePost trade = tradePostService.findById(id);
    	model.addAttribute("trade", trade);
    	return "trade_detail";
    }
    
    @GetMapping("/trades/{id}/contact")
    public String contactTradeAuthor(@PathVariable Long id, Model model, HttpSession session) {
    	
        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login";
        }

        TradePost trade = tradePostService.findById(id);

        if (loggedUser.getId().equals(trade.getAuthor().getId())) {
            return "redirect:/trades/" + id;
        }

        model.addAttribute("trade", trade);
        model.addAttribute("loggedUser", loggedUser);

        return "trade_contact";
    }
    
    @PostMapping("/trades/{id}/contact")
    public String sendMessage(
            @PathVariable Long id,
            @RequestParam String content,
            HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login";
        }

        TradePost trade = tradePostService.findById(id);

        TradeMessage message = new TradeMessage();

        message.setSender(loggedUser);
        message.setReceiver(trade.getAuthor());
        message.setTradePost(trade);
        message.setContent(content);
        message.setCreatedAt(LocalDateTime.now());

        tradeMessageService.save(message);

        return "redirect:/trades/" + id;
    }
    
    @GetMapping("/my-trades")
    public String getMyTrades(Model model, HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login";
        }

        List<TradePost> trades = tradePostService.findByAuthor(loggedUser);

        model.addAttribute("trades", trades);

        return "my_trades";
    }
    
    @PostMapping("/trades/{id}/delete")
    public String deleteTrade(@PathVariable Long id, HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login";
        }

        TradePost trade = tradePostService.findById(id);

        if (!trade.getAuthor().getId().equals(loggedUser.getId())) {
            return "redirect:/trades/" + id;
        }

        tradePostService.delete(trade);

        return "redirect:/my-trades";
    }
    
    @GetMapping("/trades/{id}/edit")
    public String showEditTradeForm(
            @PathVariable Long id,
            Model model,
            HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login";
        }

        TradePost trade = tradePostService.findById(id);

        if (!trade.getAuthor().getId().equals(loggedUser.getId())) {
            return "redirect:/trades/" + id;
        }

        model.addAttribute("tradePost", trade);
        model.addAttribute("areas", areaService.findAll());

        return "trade_edit";
    }
    
    @PostMapping("/trades/{id}/edit")
    public String updateTrade(
            @PathVariable Long id,
            @ModelAttribute TradePost updatedTrade,
            HttpSession session) {

        User loggedUser = (User) session.getAttribute("loggedUser");

        if (loggedUser == null) {
            return "redirect:/login";
        }

        TradePost trade = tradePostService.findById(id);

        if (!trade.getAuthor().getId().equals(loggedUser.getId())) {
            return "redirect:/trades/" + id;
        }

        trade.setTitle(updatedTrade.getTitle());
        trade.setRequestedItem(updatedTrade.getRequestedItem());
        trade.setOfferedItem(updatedTrade.getOfferedItem());
        trade.setDescription(updatedTrade.getDescription());
        trade.setMeetingArea(updatedTrade.getMeetingArea());

        tradePostService.save(trade);

        return "redirect:/my-trades";
    }
}