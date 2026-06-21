package it.samuele.souls.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import it.samuele.souls.model.TradeMessage;
import it.samuele.souls.model.TradePost;
import it.samuele.souls.model.User;

public interface TradeMessageRepository extends JpaRepository<TradeMessage, Long> {

    List<TradeMessage> findByTradePost(TradePost tradePost);

    List<TradeMessage> findBySenderOrReceiver(User sender, User receiver);
    
    List<TradeMessage> findByTradePostOrderByCreatedAtAsc(TradePost tradePost);
}