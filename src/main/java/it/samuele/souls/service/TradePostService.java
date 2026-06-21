package it.samuele.souls.service;

import java.util.List;

import org.springframework.stereotype.Service;

import it.samuele.souls.model.TradePost;
import it.samuele.souls.model.User;
import it.samuele.souls.repository.TradePostRepository;

@Service
public class TradePostService {

    private final TradePostRepository tradePostRepository;

    public TradePostService(TradePostRepository tradePostRepository) {
        this.tradePostRepository = tradePostRepository;
    }

    public List<TradePost> findAll() {
        return tradePostRepository.findAll();
    }

    public TradePost save(TradePost tradePost) {
        return tradePostRepository.save(tradePost);
    }

    public TradePost findById(Long id) {
        return tradePostRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Trade post non trovato"));
    }
    
    public List<TradePost> findByAuthor(User author) {
        return tradePostRepository.findByAuthor(author);
    }
    
    public void delete(TradePost tradePost) {
        tradePostRepository.delete(tradePost);
    }
    
}