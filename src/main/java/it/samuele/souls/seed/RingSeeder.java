package it.samuele.souls.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.samuele.souls.model.Ring;
import it.samuele.souls.repository.RingRepository;

@Service
public class RingSeeder {

    @Autowired
    private RingRepository ringRepository;

    public void seed() {
    	
        if (ringRepository.count() > 0) return;
        
        Ring covetousSilverSerpentRing = new Ring(
        	    "Covetous Silver Serpent Ring",
        	    "The serpent is an imperfect dragon and a symbol of the Undead. Its habit of devouring prey larger than itself has long associated it with greed. This silver ring, engraved with the image of a serpent, rewards its wearer with additional souls from fallen enemies.",
        	    "/images/covetous-silver-serpent-ring.png",
        	    false,
        	    "Increases souls gained from defeated enemies by 25%"
        	);
   

        	Ring whiteSeanceRing = new Ring(
        	    "White Seance Ring",
        	    "A divine ring entrusted to the head bishop of the Way of White, an apostle of Allfather Lloyd, uncle of Lord Gwyn. Grants additional attunement slots. The head bishop serves as guardian of law and hierarchy and is counted among the great royals of Thorolund.",
        	    "/images/white-seance-ring.png",
        	    false,
        	    "Grants additional attunement slots"
        	);

        	Ring wolfRing = new Ring(
        	    "Wolf Ring",
        	    "One of the special rings granted to Gwyn's Four Knights. The Wolf Ring belonged to Artorias the Abysswalker, whose unshakable will and unmatched skill with a greatsword became legendary throughout Lordran.",
        	    "/images/wolf-ring.png",
        	    false,
        	    "Increases Poise by 40"
        	);

        	Ring fogRing = new Ring(
        	    "Fog Ring",
        	    "Those who earn Alvina's friendship receive this mysterious ring. Resembling a luminous pearl of pure white light, it conceals the wearer's presence and makes them far more difficult to detect.",
        	    "/images/fog-ring.png",
        	    false,
        	    "Conceals the wearer's presence"
        	);

        	Ring hornetRing = new Ring(
        	    "Hornet Ring",
        	    "One of the special rings granted to Gwyn's Four Knights. The Hornet Ring belonged to Lord's Blade Ciaran. By enhancing critical attacks, it allows its wearer to strike with the same deadly precision that once claimed Gwyn's enemies.",
        	    "/images/hornet-ring.png",
        	    false,
        	    "Boosts critical attack damage"
        	);

        	Ring sunsFirstborn = new Ring(
        	    "Ring of the Sun's Firstborn",
        	    "This ancient ring was once worn by Gwyn's firstborn, the god who inherited the power of sunlight. It strengthens miracles. Once revered as a god of war, his foolishness led to the loss of his annals and the revocation of his divine status. Today, even his name has been forgotten.",
        	    "/images/suns-firstborn.png",
        	    false,
        	    "Boosts the power of miracles"
        	);

        	Ring favorRing = new Ring(
        	    "Ring of Favor and Protection",
        	    "A ring symbolizing the favor and protection of the goddess Fina, renowned in legend for her fatal beauty. It grants increased health, stamina, and equip load, but breaks permanently if removed.",
        	    "/images/favor-ring.png",
        	    false,
        	    "Increases HP, stamina, and maximum equip load. Breaks if removed."
        	);

        	Ring leoRing = new Ring(
        	    "Leo Ring",
        	    "One of the special rings granted to Gwyn's Four Knights. The Leo Ring belonged to Dragonslayer Ornstein. It strengthens counterattacks performed with thrusting weapons. Legends claim his spear was powerful enough to split a boulder in two.",
        	    "/images/leo-ring.png",
        	    false,
        	    "Increases the power of thrust counterattacks by 40%"
        	);

        	Ring hawkRing = new Ring(
        	    "Hawk Ring",
        	    "One of the special rings granted to Gwyn's Four Knights. The Hawk Ring belonged to Hawkeye Gough, commander of the Great Archers. It extends the range of bows, allowing arrows to fly as though fired from Gough's mighty greatbow, the weapon that once brought dragons crashing from the sky.",
        	    "/images/hawk-ring.png",
        	    false,
        	    "Increases the range of bows and crossbows by 65% and extends zoom distance while aiming"
        	);

        	Ring evilEye = new Ring(
        	    "Ring of the Evil Eye",
        	    "According to legend, this ring contains the spirit of the Evil Eye, a dark beast that once ravaged Astora. The strength of the Evil Eye never fades, and its wearer absorbs vitality from fallen foes.",
        	    "/images/evil-eye.png",
        	    false,
        	    "Absorbs 30 HP from each defeated enemy"
        	);

        	Ring cloranthyRing = new Ring(
        	    "Cloranthy Ring",
        	    "An ancient ring engraved with a large green flower. Its origins are unknown, but it grants its wearer enhanced stamina regeneration, allowing for quicker recovery during combat.",
        	    "/images/cloranthy-ring.png",
        	    false,
        	    "Increases stamina regeneration speed by 20%"
        	); 
       
        
        	Ring tinyBeingsRing = new Ring(
        		    "Tiny Being's Ring",
        		    "A ring set with a tiny ancient red jewel. Though small and seemingly insignificant, such treasures can ease the burden of a long journey. The ring grants a slight increase to the wearer's vitality.",
        		    "/images/tiny-beings-ring.png",
        		    false,
        		    "Increases maximum HP by 5%"
        		);

        		Ring havelRing = new Ring(
        		    "Havel's Ring",
        		    "This ring bears the name of Havel the Rock, a longtime comrade of Lord Gwyn. Havel's warriors wore this ring as a symbol of their faith in their commander. It grants the strength needed to carry heavier equipment.",
        		    "/images/havel-ring.png",
        		    false,
        		    "Increases maximum equip load by 50%"
        		);

        		Ring steelProtection = new Ring(
        		    "Ring of Steel Protection",
        		    "A ring once worn by the legendary King Rendal. It grants both physical and mental fortitude, reducing the impact of enemy attacks upon its wearer.",
        		    "/images/steel-protection.png",
        		    false,
        		    "Increases physical defense by 50"
        		);

        		Ring flameStoneplate = new Ring(
        		    "Flame Stoneplate Ring",
        		    "Stone rings were symbols of true knights, granting the resilience needed to overcome adversity. This ring enhances resistance against fire and flame-based attacks.",
        		    "/images/flame-stoneplate.png",
        		    false,
        		    "Increases fire defense by 50"
        		);

        		Ring spellStoneplate = new Ring(
        		    "Magic Stoneplate Ring",
        		    "Stone rings were symbols of true knights, granting the resilience needed to overcome adversity. This ring strengthens the wearer's defense against magical attacks.",
        		    "/images/spell-stoneplate.png",
        		    false,
        		    "Increases magic defense by 50"
        		);

        		Ring thunderStoneplate = new Ring(
        		    "Thunder Stoneplate Ring",
        		    "Stone rings were symbols of true knights, granting the resilience needed to overcome adversity. This ring protects its wearer from lightning-based attacks.",
        		    "/images/thunder-stoneplate.png",
        		    false,
        		    "Increases lightning defense by 50"
        		);

        		Ring speckledStoneplate = new Ring(
        		    "Speckled Stoneplate Ring",
        		    "A rare stone ring that embodies the resilience of a true knight. Its mottled surface reflects a balance of powers, providing protection against multiple forms of elemental damage.",
        		    "/images/speckled-stoneplate.png",
        		    false,
        		    "Adds 25 points of magic, fire, and lightning defense"
        		);
        	
        		Ring bloodBiteRing = new Ring(
        			    "Bloodbite Ring",
        			    "One of the cursed rings commissioned by Sir Arstor of Carim. Despite the sinister rumors surrounding its creation, this ring is undeniably useful, as it greatly increases resistance to bleeding.",
        			    "/images/blood-bite-ring.png",
        			    false,
        			    "Increases bleed resistance by 400%"
        			);

        			Ring poisonBiteRing = new Ring(
        			    "Poisonbite Ring",
        			    "One of the cursed rings commissioned by Sir Arstor of Carim. Despite the dark tales associated with it, this ring is undeniably useful, as it greatly increases resistance to poison.",
        			    "/images/poison-bite-ring.png",
        			    false,
        			    "Increases poison resistance by 400%"
        			);

        			Ring curseBiteRing = new Ring(
        			    "Cursebite Ring",
        			    "One of the cursed rings commissioned by Sir Arstor of Carim. Despite the sinister rumors surrounding its creation, this ring is undeniably useful, as it greatly increases resistance to curses.",
        			    "/images/curse-bite-ring.png",
        			    false,
        			    "Increases curse resistance by 400%"
        			);

        			Ring redTearStone = new Ring(
        			    "Red Tearstone Ring",
        			    "The rare gem known as a Tearstone possesses the unusual ability to sense impending death. When its wearer stands on the brink of defeat, the stone awakens and grants tremendous offensive power.",
        			    "/images/red-tear-stone.png",
        			    false,
        			    "Increases attack power by 50% when HP falls below 20%"
        			);

        			Ring blueTearStone = new Ring(
        			    "Blue Tearstone Ring",
        			    "The rare gem known as a Tearstone possesses the unusual ability to sense impending death. When its wearer is close to death, the stone responds by greatly increasing defensive capabilities.",
        			    "/images/blue-tear-stone.png",
        			    false,
        			    "Increases defense by 50% when HP falls below 20%"
        			);

        			Ring sacrificeRing = new Ring(
        			    "Ring of Sacrifice",
        			    "A mysterious ring created through a sacrificial rite dedicated to Velka, the Goddess of Sin. The ring protects its wearer from the consequences of death, though it shatters in the process.",
        			    "/images/sacrifice-ring.png",
        			    false,
        			    "Prevents the loss of souls and humanity upon death, but breaks when used."
        			);

        			Ring rareSacrificeRing = new Ring(
        			    "Rare Ring of Sacrifice",
        			    "A rare and mysterious ring created through a sacrificial rite dedicated to Velka, the Goddess of Sin. It protects its wearer from the consequences of death, though the ring itself is consumed in exchange.",
        			    "/images/rare-sacrifice-ring.png",
        			    false,
        			    "Prevents the loss of souls and humanity upon death and also removes curse, but breaks when used."
        			);

        			Ring orangeCharredRing = new Ring(
        			    "Orange Charred Ring",
        			    "An orange ring enchanted by a witch. Since birth, its owner suffered from burns caused by lava, and his witch sisters gifted him this special ring. Foolishly, he later lost it, and from that tragedy was born the terrible Centipede Demon.",
        			    "/images/orange-charred-ring.png",
        			    true,
        			    "Reduces lava damage and allows limited movement across lava."
        			);
        		
		ringRepository.saveAll(List.of(
			    cloranthyRing,
			    tinyBeingsRing,
			    havelRing,
			    steelProtection,
			    flameStoneplate,
			    spellStoneplate,
			    thunderStoneplate,
			    speckledStoneplate,
			    bloodBiteRing,
			    poisonBiteRing,
			    curseBiteRing,
			    redTearStone,
			    blueTearStone,
			    sacrificeRing,
			    rareSacrificeRing,
			    orangeCharredRing,
			    evilEye,
			    hawkRing,
			    leoRing,
			    favorRing,
			    sunsFirstborn,
			    hornetRing,
			    fogRing,
			    wolfRing,
			    whiteSeanceRing,
			    covetousSilverSerpentRing
			));
		}
    }