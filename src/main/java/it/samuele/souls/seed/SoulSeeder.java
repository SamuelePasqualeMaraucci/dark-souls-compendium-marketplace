package it.samuele.souls.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import it.samuele.souls.model.Soul;
import it.samuele.souls.repository.SoulRepository;

@Service
public class SoulSeeder {

    @Autowired
    private SoulRepository soulRepository;

    public void seed() {
    	
        if (soulRepository.count() > 0) return;
     
        Soul moonlightButterflySoul = new Soul(
        	    "Soul of the Moonlight Butterfly",
        	    "Soul of the mystical Moonlight Butterfly, which flutters through Darkroot Garden.\n"
        	    + "Special beings possess special souls. The Butterfly's soul is one of the creations of Seath the Scaleless.\n"
        	    + "Use to acquire a large amount of souls, or to create a unique weapon.",
        	    "/images/moonlight-butterfly-soul.png",
        	    false,
        	    1200
        	);

        	Soul quelaagSoul = new Soul(
        	    "Soul of Quelaag",
        	    "Soul of Quelaag, once a daughter of the Witch of Izalith, now transformed into a Chaos Demon.\n"
        	    + "Special beings possess special souls, and Quelaag's soul contains all aspects of Chaos.\n"
        	    + "Use to acquire a large amount of souls, or to create a unique weapon.",
        	    "/images/quelaag-soul.png",
        	    false,
        	    8000
        	);

        	Soul ironGolemSoul = new Soul(
        	    "Core of an Iron Golem",
        	    "Soul serving as the core of the Iron Golem, guardian of Sen's Fortress and slayer of countless heroes seeking Anor Londo.\n"
        	    + "Its core was forged from the remains of an Everlasting Dragon.\n"
        	    + "Use to acquire a large amount of souls, or to create a unique weapon.",
        	    "/images/iron-golem-soul.png",
        	    false,
        	    8000
        	);

        	Soul ornsteinSoul = new Soul(
        	    "Soul of Ornstein",
        	    "Soul of Ornstein, the Dragonslayer Knight who guards the cathedral in the abandoned city of Anor Londo.\n"
        	    + "Special beings possess special souls. Lord Gwyn granted this soul to one of his four most trusted knights.\n"
        	    + "Use to acquire a large amount of souls, or to create a unique weapon.",
        	    "/images/ornstein-soul.png",
        	    false,
        	    12000
        	);

        	Soul smoughSoul = new Soul(
        	    "Soul of Smough",
        	    "Soul of Smough the Executioner, guardian of the cathedral in the abandoned city of Anor Londo.\n"
        	    + "Special beings possess special souls. Use the soul of this grimly cheerful executioner to acquire a large amount of souls, or to create a unique weapon.",
        	    "/images/smough-soul.png",
        	    false,
        	    12000
        	);
        
        	Soul lordSoul = new Soul(
        		    "Lord Soul",
        		    "One of the great souls discovered within the First Flame at the dawn of the Age of Fire. Lord Souls granted immense power to their bearers and shaped the fate of the world. Those who inherited them became the rulers of a new age.",
        		    "/images/lord-soul.png",
        		    true,
        		    0
        		);

        		Soul bequeathedLordSoulShard = new Soul(
        		    "Bequeathed Lord Soul Shard",
        		    "A fragment of a Lord Soul passed down by Gwyn, Lord of Sunlight. Though only a small portion of the original soul remains, it still possesses extraordinary power. Use to acquire a large amount of souls.",
        		    "/images/bequeathed-lord-soul-shard.png",
        		    true,
        		    0
        		);

        		Soul crossbreedPriscillaSoul = new Soul(
        		    "Soul of Crossbreed Priscilla",
        		    "Soul of Crossbreed Priscilla, trapped within the Painted World of Ariamis.\n"
        		    + "Special beings possess special souls. Use the soul of this crossbreed, an abomination to all life, to acquire a large amount of souls, or to create a unique weapon.",
        		    "/images/crossbreed-priscilla-soul.png",
        		    false,
        		    12000
        		);

        		Soul gwyndolinSoul = new Soul(
        		    "Soul of Dark Sun Gwyndolin",
        		    "Soul of Dark Sun Gwyndolin, deity of the Darkmoon and guardian of deserted Anor Londo.\n"
        		    + "Special beings possess special souls. Use the soul of Gwyn's youngest child to acquire a large amount of souls, or to create a unique weapon.",
        		    "/images/gwyndolin-soul.png",
        		    false,
        		    16000
        		);

        		Soul sifSoul = new Soul(
        		    "Soul of Sif",
        		    "Soul of Great Grey Wolf Sif, guardian of the grave of Artorias the Abysswalker.\n"
        		    + "Special beings possess special souls. Use the soul of Sif, who inherited the knight's divine sword, to acquire a large amount of souls, or to create a unique weapon.",
        		    "/images/sif-soul.png",
        		    false,
        		    16000
        		);

        		Soul gwynSoul = new Soul(
        		    "Soul of Gwyn, Lord of Cinder",
        		    "Soul of Gwyn, Lord of Sunlight and Cinder, who linked the First Flame.\n"
        		    + "Lord Gwyn bequeathed much of his power to the gods and sacrificed himself to prolong the Age of Fire, yet the soul that remains is still immensely powerful.\n"
        		    + "Use to acquire a large amount of souls, or to create a unique weapon.",
        		    "/images/gwyn-soul.png",
        		    false,
        		    20000
        		);
        	
		soulRepository.saveAll(List.of(
			    gwynSoul,
			    moonlightButterflySoul,
			    quelaagSoul,
			    sifSoul,
			    gwyndolinSoul,
			    ironGolemSoul,
			    ornsteinSoul,
			    smoughSoul,
			    lordSoul,
			    bequeathedLordSoulShard,
			    crossbreedPriscillaSoul
			));
		
    }
   }