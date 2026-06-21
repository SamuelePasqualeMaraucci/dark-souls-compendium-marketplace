package it.samuele.souls.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.samuele.souls.model.Area;
import it.samuele.souls.repository.AreaRepository;

@Service
public class AreaSeeder {

    @Autowired
    private AreaRepository areaRepository;

    public void seed() {
        if (areaRepository.count() > 0) return;
        
        Area undeadAsylum = new Area(
        	    "Undead Asylum",
        	    "This is the area where your journey begins. The only way to leave is to reach the rocky outcrop beyond the Asylum's main gates, which can only be opened with the Big Pilgrim's Key. After leaving, the area's enemies change and it becomes inaccessible until the elevator in the Undead Parish is activated.",
        	    "/images/undead-asylum.png"
        	);

        	Area catacombs = new Area(
        	    "Catacombs",
        	    "The dark and damp Catacombs lie beneath the graveyard near Firelink Shrine. The area is inhabited by animated skeletons sustained by the necromancers dwelling within. Here, players can obtain the Rite of Kindling by defeating Pinwheel, allowing bonfires to be kindled further than before. The path eventually leads to the Tomb of the Giants.",
        	    "/images/catacombs.png"
        	);

        	Area darkrootBasin = new Area(
        	    "Darkroot Basin",
        	    "A secluded area connected to Darkroot Garden. It is home to powerful enemies, hidden treasures, and serves as one of the main routes to the Valley of Drakes.",
        	    "/images/darkroot-basin.png"
        	);

        	Area kilnOfTheFirstFlame = new Area(
        	    "Kiln of the First Flame",
        	    "This area becomes accessible after placing the Lord Souls of the Bed of Chaos, the Four Kings, Gravelord Nito, and Seath the Scaleless into the Lordvessel at Firelink Altar. The Kiln houses the First Flame, where the Lords first discovered their souls during the Age of Ancients.",
        	    "/images/kiln-of-the-first-flame.jpg"
        	);

        	Area paintedWorldOfAriamis = new Area(
        	    "Painted World of Ariamis",
        	    "A snow-covered land dominated by an ancient cathedral-like structure perched atop a mountain and surrounded by cliffs. Many of the enemies found here are unique to the area, while those encountered elsewhere grant significantly more souls when defeated within the Painted World.",
        	    "/images/painted-world-of-ariamis.jpg"
        	);

        	Area tombOfGiants = new Area(
        	    "Tombs of Giants",
        	    "The Tomb of the Giants can be reached through the Catacombs after defeating Pinwheel. Much of the area is shrouded in near-total darkness, making exploration extremely difficult without a source of light such as the Cast Light sorcery, the Sunlight Maggot, or the Skull Lantern.",
        	    "/images/tomb-of-the-giants.png"
        	);

        	Area crystalCave = new Area(
        	    "Crystal Cave",
        	    "The Crystal Cave is connected to The Duke's Archives near the final bonfire. At its deepest point lies Seath the Scaleless's arena, containing the Primordial Crystal that grants him immortality.",
        	    "/images/crystal-cave.png"
        	);

        	Area dukesArchives = new Area(
        	    "Duke's Archive",
        	    "The Duke's Archives are a massive library-fortress located in Anor Londo. They contain vast stores of knowledge, including powerful sorceries and magical relics. Here, players can learn Crystal Sorceries and obtain valuable embers and equipment.",
        	    "/images/dukes-archives.png"
        	);

        	Area demonRuins = new Area(
        	    "Demon Ruins",
        	    "Located beyond Quelaag's Domain, the Demon Ruins serve as the gateway to Lost Izalith. Upon arrival, much of the area is submerged in lava until Ceaseless Discharge is defeated. Once the lava recedes, players can descend further and eventually reach Lost Izalith.",
        	    "/images/demon-ruins.jpg"
        	);

        	Area quelaagDomain = new Area(
        	    "Quelaag's Domain",
        	    "Numerous Egg Carriers inhabit the web-filled tunnels surrounding Quelaag's Domain. The area contains the arena where Chaos Witch Quelaag is fought, as well as her sister's hidden chamber and bonfire. The second Bell of Awakening is located just beyond the boss encounter.",
        	    "/images/quelaag-domain.png"
        	);	
		
        	Area darkrootGarden = new Area(
        		    "Darkroot Garden",
        		    "Darkroot Garden is usually accessible early in the game by descending the stairs near Blacksmith Andre in the Undead Parish. It can also be reached through Darkroot Basin, although this route is far more dangerous for low-level characters. The forest is home to powerful enemies and serves as the domain of the area's boss, Great Grey Wolf Sif. Part of the forest is also inhabited by members of the Forest Hunter covenant, led by Alvina of the Darkroot Wood.",
        		    "/images/darkroot-garden.png"
        		);

        		Area anorLondo = new Area(
        		    "Anor Londo",
        		    "Anor Londo becomes accessible through the golden Ring of Light that appears after defeating the Iron Golem. It plays a central role in the game, as the Lordvessel is obtained here after defeating Dragon Slayer Ornstein and Executioner Smough and meeting Gwynevere, Princess of Sunlight. Players can also join two covenants within the city. To return to Sen's Fortress, simply speak to the Bat Wing Demon waiting near the arrival point.",
        		    "/images/anor-londo.png"
        		);

        		Area blighttown = new Area(
        		    "Blighttown",
        		    "Blighttown is a dangerous and highly vertical area filled with toxic swamps and precarious wooden structures. It can be accessed through the Depths after defeating the Gaping Dragon and obtaining the Blighttown Key, or through the Valley of Drakes via Darkroot Basin.",
        		    "/images/blighttown.png"
        		);

        		Area depths = new Area(
        		    "Depths",
        		    "Those cast out from the Undead Burg struggle to survive in the Depths, a damp and sunless underground settlement. Much of the area consists of a flooded maze filled with dangerous enemies and hidden passages.",
        		    "/images/depths.png"
        		);

        		Area valleyOfDrakes = new Area(
        		    "Valley of Drakes",
        		    "A narrow valley inhabited by numerous drakes and the sleeping Undead Dragon. It serves as an important shortcut connecting several major areas of Lordran.",
        		    "/images/valley-of-drakes.png"
        		);

        		Area undeadBurg = new Area(
        		    "Undead Burg",
        		    "Undead Burg is a ruined settlement and defensive stronghold located beneath the Undead Parish and Sen's Fortress. Populated by Hollows afflicted by the Darksign, it serves as a mandatory passage for the Chosen Undead. The area is filled with wandering clerics, Hollow soldiers, and dangerous enemies, forming a barrier intended to prevent travelers from reaching Anor Londo.",
        		    "/images/undead-burg.png"
        		);

        		Area greatHollow = new Area(
        		    "The Great Hollow",
        		    "The Great Hollow is a massive hollow tree whose twisting branches and roots lead deep beneath Lordran. Although relatively small, the area is made challenging by its treacherous descent and dangerous enemies. It can be accessed through two illusory walls hidden within Blighttown's swamp and serves as the gateway to Ash Lake.",
        		    "/images/great-hollow.png"
        		);

        		Area sensFortress = new Area(
        		    "Sen's Fortress",
        		    "Sen's Fortress is a deadly labyrinth filled with swinging blades, arrow traps, rolling boulders, and serpent soldiers. Accessible only after ringing both Bells of Awakening, it stands as the final trial before reaching Anor Londo.",
        		    "/images/sens-fortress.jpg"
        		);

        		Area lostIzalith = new Area(
        		    "Lost Izalith",
        		    "Lost Izalith was once the thriving domain of the Witch of Izalith. In an attempt to recreate the First Flame using her own Lord Soul, she lost control of the process and transformed into the Bed of Chaos. The city was subsequently overrun by demons born from the Bed of Chaos. Though Gwyn and his knights eventually defeated them, the demons were seemingly condemned to remain within the ruins of their fallen city.",
        		    "/images/lost-izalith.png"
        		);

        		Area undeadParish = new Area(
        		    "Undead Parish",
        		    "The numerous statues depicting a woman holding a child, found throughout Undead Burg, Undead Parish, and Firelink Shrine, are often interpreted as symbols of the Chosen Undead foretold to succeed Gwyn and restore the Age of Fire. This theory is reinforced by the locations of the statues, which appear in places closely connected to Gwyn's plan to guide humanity toward repeating his sacrifice. Their imagery closely resembles Christian depictions of the Virgin Mary and the infant Jesus, symbolizing the birth of a savior destined to redeem humanity through sacrifice.",
        		    "/images/undead-parish.png"
        		);

        		Area newLondoRuins = new Area(
        		    "New Londo Ruins",
        		    "New Londo was once a prosperous human kingdom near Anor Londo, ruled by the Four Kings, who were granted fragments of Gwyn's Lord Soul. After Gwyn's sacrifice, the primordial serpent Darkstalker Kaathe corrupted the Four Kings, leading them to embrace the Abyss and transform their knights into Darkwraiths. As the Abyss consumed the city, the gods flooded New Londo to contain the threat, sacrificing its entire population. The inhabitants became ghosts, while the Four Kings remained sealed within the Abyss. Much later, the Chosen Undead can enter the ruins, traverse the Abyss, and defeat the Four Kings to claim their fragment of the Lord Soul.",
        		    "/images/new-londo-ruins.png"
        		);

		areaRepository.saveAll(List.of(
			    sensFortress,
			    catacombs,
			    undeadBurg,
			    greatHollow,
			    lostIzalith,
			    undeadParish,
			    newLondoRuins,
			    valleyOfDrakes,
			    depths,
			    blighttown,
			    anorLondo,
			    darkrootGarden,
			    quelaagDomain,
			    demonRuins,
			    dukesArchives,
			    crystalCave,
			    tombOfGiants,
			    paintedWorldOfAriamis,
			    kilnOfTheFirstFlame,
			    darkrootBasin,
			    undeadAsylum
			));
    }   
}