package it.samuele.souls.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.samuele.souls.model.Enemy;
import it.samuele.souls.repository.EnemyRepository;

@Service
public class EnemySeeder {

    @Autowired
    private EnemyRepository enemyRepository;

    public void seed() {
        if (enemyRepository.count() > 0) return;
        
    Enemy blackKnight = new Enemy ("Black Knight", "I Cavalieri Neri vengono incontrati singolarmente in diverse aree del gioco come sfide per i giocatori e non ricompaiono una volta uccisi, fatta eccezione per quelli alla Fornace della Prima Fiamma. Brandiscono armi lente ma devastanti, si difendono con lo Scudo del cavaliere nero e indossano il Set del Cavaliere Nero. I Cavalieri Neri erano un tempo i fieri Cavalieri d'Argento di Gwyn, Lord del Sole. Tempo addietro combatterono i demoni del caos e le loro armature si tinsero di nero, fornendo loro una maggiore resistenza al fuoco. Molti di loro viaggiarono insieme a Lord Gwyn alla Fornace della Prima Fiamma e vennero ridotti in cenere quando egli vincolò il fuoco, ritrovandosi a vagare per il mondo come spiriti incorporei. Alcuni di loro possono essere ancora visti viaggiare senza meta lungo le scale che conducono alla fornace.", "/images/black-knight.png");
	Enemy titaniteDemon = new Enemy ("Titanite Demon", "Il Demone di Titanite, noto anche come Demone Predatore o Demone Senza Volto, è un nemico temibile che spesso protegge oggetti preziosi o aree importanti in Dark Souls. È anche una delle poche fonti di rara Titanite Demoniaca, utilizzata per potenziare le armi. In mischia, attacca brandendo il suo Asta di Titanite. Come suggerisce il nome, in rari casi l'Asta può essere usata dal demone per afferrare e immobilizzare il giocatore, infliggendogli danni ingenti o addirittura mortali. A distanza, lancia potenti fulmini a lungo raggio. Mentre gli attacchi di fulmine del Demone di Titanite possono essere bloccati dagli ostacoli, l'Asta può attraversare i muri, rendendolo pericoloso anche se ci si ripara dietro una copertura. I giocatori possono sfruttare la lentezza di rotazione del demone per attaccarlo alle spalle; tuttavia, devono comunque fare attenzione ai suoi salti e ai colpi di coda. Sebbene tutti i Demoni di Titanite sembrino uguali, alcuni sono molto più potenti di altri, quindi riuscire a ucciderne uno non significa necessariamente essere preparati ad affrontarli tutti.", "/images/titanite-demon.jpg");
	Enemy undeadSoldier = new Enemy ("Undead soldier", "Esistono tre varianti di questo nemico: una armata di spada e scudo, una di lancia e scudo e una di balestra. Si incontrano principalmente nelle aree di livello inferiore, come il Borgo dei Non Morti e la Chiesa dei Non Morti.", "/images/undead-soldier.png");
	Enemy balderKnight = new Enemy ("Balder Knight", "Esistono tre varietà di cavalieri di Balder: quelli che brandiscono la spada da lato, quelli che brandiscono lo stocco e quelli che sparano con la balestra. Quelli che utilizzano lo stocco sono i più forti e lasciano più anime. I cavalieri muniti di stocco possono cambiare posa di combattimento, portando l'arma davanti al petto e puntandola verso il giocatore. Quando la sua posizione è alterata, può parare gli attacchi del giocatore.", "/images/balder-knight.png");
	Enemy berenikeKnight = new Enemy ("Berenike Knight", "Uno appare nella Chiesa dei Non Morti come mini-boss e sorveglia l'Anima di Guardiana del Fuoco. Altri che riappaiono si trovano invece nella Fortezza di Sen e nel Mondo Dipinto di Ariamis. I loro attacchi possono essere parati, ma non è possibile sferrare un colpo critico. Grandi e con indosso il set d'acciaio, brandiscono delle mazze o degli spadoni, a seconda del luogo in cui vengono affrontati, e si difendono con lo Scudo a torre. I cavalieri di Berenike erano un tempo considerati il non plus ultra della potenza ed erano rinnovati per il loro equipaggiamento pesante. Innumerevoli cavalieri dei loro ranghi divennero non morti e si avventurarono a Lordran. Il loro viaggio fu però vano, in quanto divennero esseri vuoti e una minaccia per tutti gli altri non morti.", "/images/berenike-knight.png");
	
	enemyRepository.saveAll(List.of(
		    blackKnight,
		    titaniteDemon,
		    undeadSoldier,
		    balderKnight,
		    berenikeKnight
		));
	}
}