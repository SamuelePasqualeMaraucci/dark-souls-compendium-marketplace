package it.samuele.souls.service;

import java.util.List;

import org.springframework.stereotype.Service;

import it.samuele.souls.model.TradeMessage;
import it.samuele.souls.model.TradePost;
import it.samuele.souls.model.User;
import it.samuele.souls.repository.TradeMessageRepository;

@Service
public class TradeMessageService {

    private final TradeMessageRepository tradeMessageRepository;

    public TradeMessageService(TradeMessageRepository tradeMessageRepository) {
        this.tradeMessageRepository = tradeMessageRepository;
    }

    public TradeMessage save(TradeMessage message) {
        return tradeMessageRepository.save(message);
    }

    public List<TradeMessage> findByTradePost(TradePost tradePost) {
        return tradeMessageRepository.findByTradePost(tradePost);
    }

    public List<TradeMessage> findByUser(User user) {
        return tradeMessageRepository.findBySenderOrReceiver(user, user);
    }
    
    public List<TradeMessage> findByTradePostOrdered(TradePost tradePost) {
        return tradeMessageRepository.findByTradePostOrderByCreatedAtAsc(tradePost);
    }
}