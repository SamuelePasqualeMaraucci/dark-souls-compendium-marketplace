package it.samuele.souls.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.samuele.souls.model.Area;
import it.samuele.souls.model.TradePost;
import it.samuele.souls.model.User;
import it.samuele.souls.repository.AreaRepository;
import it.samuele.souls.repository.TradePostRepository;
import it.samuele.souls.repository.UserRepository;
@Service
public class TradePostSeeder {

    @Autowired
    private TradePostRepository tradePostRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AreaRepository areaRepository;

    public void seed() {
        if (tradePostRepository.count() > 0) return;

        User user = userRepository.findByUsername("test")
                .orElseThrow(() -> new RuntimeException("Utente test non trovato"));
        
        Area anorLondo = areaRepository.findByName("Anor Londo");
        Area undeadBurg = areaRepository.findByName("Undead Burg");

        TradePost trade1 = new TradePost(
                "Cerco Anello di Havel",
                "Mi serve per completare una build pesante. Possiamo incontrarci vicino al falò.",
                "Anello di Havel",
                "Umanità x5",
                user,
                anorLondo
        );

        TradePost trade2 = new TradePost(
                "Offro Titanite del demone",
                "La cedo volentieri in cambio di un oggetto raro.",
                "Oggetto raro",
                "Titanite del demone",
                user,
                undeadBurg
        );

        tradePostRepository.saveAll(List.of(trade1, trade2));
    }
}