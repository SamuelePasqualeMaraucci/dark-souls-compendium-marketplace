package it.samuele.souls.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import it.samuele.souls.model.TradePost;
import java.util.List;

import it.samuele.souls.model.User;

public interface TradePostRepository extends JpaRepository<TradePost, Long> {
	List<TradePost> findByAuthor(User author);
}