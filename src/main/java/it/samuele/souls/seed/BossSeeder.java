package it.samuele.souls.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.samuele.souls.model.Area;
import it.samuele.souls.model.Boss;
import it.samuele.souls.repository.AreaRepository;
import it.samuele.souls.repository.BossRepository;

@Service
public class BossSeeder {

    @Autowired
    private BossRepository bossRepository;
    
    @Autowired
    private AreaRepository areaRepository;
    
    public void seed() {
        if (bossRepository.count() > 0) return;
        
        Area undeadAsylum = areaRepository.findByName("Undead Asylum");
        Area catacombs = areaRepository.findByName("Catacombs");
        Area darkrootBasin = areaRepository.findByName("Darkroot Basin");
        Area kilnOfTheFirstFlame = areaRepository.findByName("Kiln of the First Flame");
        Area paintedWorldOfAriamis = areaRepository.findByName("Painted World of Ariamis");
        Area tombOfGiants = areaRepository.findByName("Tombs of Giants");
        Area crystalCave = areaRepository.findByName("Crystal Cave");
        Area dukesArchives = areaRepository.findByName("Duke's Archive");
        Area demonRuins = areaRepository.findByName("Demon Ruins");
        Area quelaagDomain = areaRepository.findByName("Quelaag's Domain");
        Area darkrootGarden = areaRepository.findByName("Darkroot Garden");
        Area anorLondo = areaRepository.findByName("Anor Londo");
        Area blighttown = areaRepository.findByName("Blighttown");
        Area depths = areaRepository.findByName("Depths");
        Area valleyOfDrakes = areaRepository.findByName("Valley of Drakes");
        Area undeadBurg = areaRepository.findByName("Undead Burg");
        Area greatHollow = areaRepository.findByName("The Great Hollow");
        Area sensFortress = areaRepository.findByName("Sen's Fortress");
        Area lostIzalith = areaRepository.findByName("Lost Izalith");
        Area undeadParish = areaRepository.findByName("Undead Parish");
        Area newLondoRuins = areaRepository.findByName("New Londo Ruins");
        
        Boss taurusDemon = new Boss(
        	    true,
        	    true,
        	    "Taurus Demon",
        	    undeadBurg,
        	    "Taurus Demons are creatures born from the Chaos Flame after the Witch of Izalith's failed attempt to recreate the First Flame using her Lord Soul. Considered lesser demons, they spread throughout Lordran, with one taking residence atop the Undead Burg while others remained within the Demon Ruins near Lost Izalith.",
        	    "A quick way to defeat the Taurus Demon is to climb the nearby tower and perform a plunging attack from above. It is recommended to eliminate the two Hollow Soldiers guarding the tower first, as they can interfere during the fight.",
        	    "/images/taurus-demon.jpg",
        	    3000
        	);
        
        Boss asylumDemon = new Boss(
        	    true,
        	    true,
        	    "Asylum Demon",
        	    undeadAsylum,
        	    "The Asylum Demon is a lesser demon born from the Chaos Flame after the Witch of Izalith's failed attempt to recreate the First Flame. It was assigned to guard the Undead Asylum, a prison designed to isolate the Undead from the rest of the world. When the Chosen Undead attempts to escape, the demon blocks the main exit and serves as the first major obstacle of the journey.",
        	    "If players choose to flee during their first encounter, they will be forced to face the demon later. Returning through the upper walkway allows for a plunging attack that can remove a significant portion of its health. However, remaining on the platform for too long is dangerous, as the demon can leap upward and destroy it.",
        	    "/images/asylum-demon.jpg",
        	    2000
        	);
        
        Boss ironGolem = new Boss(
        	    true,
        	    true,
        	    "Iron Golem",
        	    sensFortress,
        	    "The Iron Golem stands as the guardian of Sen's Fortress and the final challenge before Anor Londo. According to item descriptions, its core was forged using the remains of an Everlasting Dragon, granting the construct immense strength and durability.",
        	    "Defeating the Giant hurling explosive bombs from the fortress rooftop makes the battle considerably easier, allowing players to focus entirely on the boss without having to avoid incoming explosives.",
        	    "/images/iron-golem.jpg",
        	    40000
        	);
        
        Boss bellfryGargoyles = new Boss(
        	    true,
        	    true,
        	    "Bellfry Gargoyles",
        	    undeadParish,
        	    "The Bell Gargoyles are stone guardians tasked with protecting the first Bell of Awakening atop the Undead Parish. Although initially fought alone, a second gargoyle joins the battle once the first has lost enough health.",
        	    "The battle becomes much easier by focusing on the first gargoyle before the second arrives. Weapons infused with lightning or gold pine resin are particularly effective.",
        	    "/images/belfry-gargoyles.jpeg",
        	    10000
        	);
        
        Boss moonlightButterfly = new Boss(
        	    true,
        	    true,
        	    "Moonlight Butterfly",
        	    darkrootGarden,
        	    "The Moonlight Butterfly is a mysterious magical creature found within Darkroot Garden. Its origin remains unclear, though it is strongly associated with Seath the Scaleless and crystal sorcery.",
        	    "The butterfly spends much of the fight flying out of melee range. Ranged attacks or patience are often required until it lands on the bridge.",
        	    "/images/moonlight-butterfly.jpg",
        	    10000
        	);
        
        Boss darkSunGwyndolin = new Boss(
        		true,
        		true,
        		"Dark Sun Gwyndolin",
        		anorLondo,
        		"Dark Sun Gwyndolin is the youngest child of Gwyn, Lord of Cinder, and the last remaining deity in Anor Londo. Raised as a daughter due to his affinity with the moon, Gwyndolin commands powerful illusions that preserve the city's appearance long after the gods have departed. He serves as the leader of the Blade of the Darkmoon covenant and guards the secrets of Anor Londo.",
        		"Gwyndolin constantly retreats while casting powerful sorceries and miracles. Taking cover behind the pillars is essential for avoiding his attacks. Players with ranged weapons or fast movement speed will have a much easier time closing the distance.",
        		"/images/gwyndolin.jpg",
        		40000
        	);

        Boss ceaselessDischarge = new Boss(
        		true,
        		true,
        		"Ceaseless Discharge",
        		demonRuins,
        		"Ceaseless Discharge is the son of the Witch of Izalith and one of the many demons born from the Chaos Flame. He endlessly mourns the death of his sister, guarding the robes she left behind near Lost Izalith. His immense body constantly leaks molten lava, giving rise to his name.",
        		"After collecting the Gold-Hemmed Black Set, players can lure Ceaseless Discharge back toward the fog gate. If he follows, he will leap across the chasm and cling to the ledge, allowing him to be defeated with only a few attacks.",
        		"/images/ceaseless-discharge.jpg",
        		20000
        	);

        Boss demonFiresage = new Boss(
        		true,
        		true,
        		"Demon Firesage",
        		demonRuins,
        		"The Demon Firesage is believed to be one of the last surviving members of the race of Fire Sages that existed before the birth of pyromancy. Twisted by Chaos, it now serves as a powerful demon dwelling within the Demon Ruins.",
        		"Although it resembles the Asylum Demon, the Firesage uses explosive fire-based attacks with a larger area of effect. Staying close to its sides or behind it is generally safer than remaining directly in front.",
        		"/images/demon-firesage.jpg",
        		20000
        );

        Boss centipedeDemon = new Boss(
        		true,
        		true,
        		"Centipede Demon",
        		demonRuins,
        		"The Centipede Demon is a grotesque creature corrupted by the Chaos Flame. It inhabits the lava-filled caverns leading to Lost Izalith and possesses the Orange Charred Ring, an item that allows safe traversal of lava.",
        		"The arena is largely covered by lava, leaving very little room to fight. Cutting off one of the demon's limbs can reward the player with the Orange Charred Ring before the battle is over.",
        		"/images/centipede-demon.jpg",
        		40000
        	);

        Boss bedOfChaos = new Boss(
        		true,
        		true,
        		"Bed of Chaos",
        		lostIzalith,
        		"The Bed of Chaos was created when the Witch of Izalith attempted to recreate the First Flame using her Lord Soul. The experiment failed catastrophically, giving birth to the Chaos Flame and transforming both the Witch and her followers into demons. It is one of the four beings that possess a Lord Soul.",
        		"Unlike most bosses in Dark Souls, the Bed of Chaos is more of a platforming challenge than a traditional fight. Players must destroy the two Chaos Orbs on either side before reaching the creature's vulnerable core.",
        		"/images/bed-of-chaos.jpg",
        		60000
        	);

        Boss sif = new Boss(
        		true,
        		true,
        		"Sif, the Great Grey Wolf",
        		darkrootBasin,
        		"Great Grey Wolf Sif was the loyal companion of Knight Artorias and now guards his master's grave in Darkroot Garden. Wielding Artorias's greatsword in its jaws, Sif protects the Covenant of Artorias ring from those who would enter the Abyss.",
        		"Remaining underneath Sif is often the safest strategy, as many of the wolf's attacks will pass overhead. As the battle progresses and Sif's health drops, the wolf begins to limp, making the encounter particularly memorable.",
        		"/images/sif.jpg",
        		40000
        	);

        Boss seathTheScaleless = new Boss(
        		true,
        		true,
        		"Seath the Scaleless",
        		crystalCave,
        		"Seath the Scaleless is a descendant of the Everlasting Dragons who was born without scales and therefore lacked immortality. Betraying his own kind during Gwyn's war against the dragons, he was rewarded with a fragment of Gwyn's Lord Soul and granted access to the Duke's Archives, where he conducted countless experiments in pursuit of eternal life.",
        		"The Primordial Crystal must be destroyed before Seath can be damaged. Players seeking the Moonlight Greatsword must cut off the tip of Seath's tail before defeating him.",
        		"/images/seath.jpg",
        		60000
        	);

        Boss gravelordNito = new Boss(
        		true,
        		true,
        		"Gravelord Nito",
        		tombOfGiants,
        		"Gravelord Nito was one of the original Lords who discovered a Lord Soul within the First Flame. As the first of the dead, he rules over death itself and commands an army of skeletons from deep within the Tomb of the Giants.",
        		"Using a Divine weapon prevents the skeletons in the arena from resurrecting. Staying near Nito can also reduce the likelihood of attracting additional skeletons during the fight.",
        		"/images/gravelord-nito.jpg",
        		60000
        	);

        Boss crossbreedPriscilla = new Boss(
        		true,
        		true,
        		"Crossbreed Priscilla",
        		paintedWorldOfAriamis,
        		"Crossbreed Priscilla is a mysterious being imprisoned within the Painted World of Ariamis. Possessing traits of both dragons and gods, she lives in peaceful isolation and does not attack unless provoked.",
        		"Priscilla is one of the few optional bosses in the game. Her invisibility can be countered by watching her footprints in the snow or by striking her before she vanishes.",
        		"/images/crossbreed-priscilla.jpg",
        		30000
        	);

        Boss gwynLordOfCinder = new Boss(
        		true,
        		true,
        		"Gwyn, Lord of Cinder",
        		kilnOfTheFirstFlame,
        		"Gwyn was the ruler of the gods and one of the original Lords who found a Lord Soul within the First Flame. Fearing the coming Age of Dark, he sacrificed himself to link the fire and prolong the Age of Fire. By the time the Chosen Undead reaches him, Gwyn has been reduced to a hollow shell of his former self.",
        		"Many of Gwyn's attacks can be parried, making him one of the most vulnerable late-game bosses for players who have mastered the parry mechanic.",
        		"/images/gwyn.jpg",
        		70000
        	);

        Boss ornsteinSmough = new Boss(
        	    true,
        	    true,
        	    "Ornstein & Smough",
        	    anorLondo,
        	    "Dragon Slayer Ornstein and Executioner Smough are the final guardians of Anor Londo. Ornstein was one of Gwyn's Four Knights and is renowned for his mastery of the dragonslayer spear, while Smough served as the city's brutal executioner. Together, they stand between the Chosen Undead and the Lordvessel.",
        	    "The fight becomes significantly easier if one boss is focused down quickly. Defeating either Ornstein or Smough causes the survivor to absorb the other's power, restoring health and gaining new abilities for the second phase.",
        	    "/images/ornstein-smough.jpg",
        	    50000
        	);
        
        Boss chaosWitchQuelaag = new Boss(
        	    true,
        	    true,
        	    "Chaos Witch Quelaag",
        	    quelaagDomain,
        	    "Chaos Witch Quelaag is one of the daughters of the Witch of Izalith. Following the birth of the Chaos Flame, she was transformed into a half-human, half-spider demon. Despite her monstrous appearance, Quelaag fiercely protects her crippled sister, known as the Fair Lady, and guards the second Bell of Awakening.",
        	    "Quelaag's attacks combine powerful melee strikes with devastating lava eruptions. Staying near her spider body rather than directly in front of her human torso makes many of her attacks easier to avoid.",
        	    "/images/chaos-witch-quelaag.jpg",
        	    20000
        	);
        
        Boss capraDemon = new Boss(
        	    true,
        	    true,
        	    "Capra Demon",
        	    undeadBurg,
        	    "The Capra Demon is a lesser demon born from the Chaos Flame created by the Witch of Izalith's failed attempt to recreate the First Flame. Unlike many of its kin that remained in the Demon Ruins, one Capra Demon found its way into the Undead Burg, where it guards the entrance to the Depths.",
        	    "The confined arena and the presence of two attack dogs make this fight particularly dangerous. Reaching the staircase quickly allows players to separate the enemies and gain a significant advantage.",
        	    "/images/capra-demon.jpg",
        	    6000
        	);
        
        Boss havel = new Boss(
        	    true,
        	    false,
        	    "Havel the Rock",
        	    undeadBurg,
        	    "Havel the Rock was a legendary bishop and fierce enemy of Seath the Scaleless. Renowned for his immense strength and his hatred of sorcery, he forged powerful stone equipment designed to resist magic. The warrior encountered within the watchtower is believed to be either Havel himself or one of his devoted followers.",
        	    "Havel's attacks are slow but capable of killing unprepared players in only a few hits. Backstabs are particularly effective, and learning the timing of his swings can turn the encounter into one of the easiest fights in the game.",
        	    "/images/havel-the-rock.jpg",
        	    1000
        	);
        
        Boss lautrec = new Boss(
        	    true,
        	    false,
        	    "Knight Lautrec of Carim",
        	    undeadParish,
        	    "Knight Lautrec of Carim is a mysterious follower of the goddess Fina, known for her dangerous and possessive love. Although he initially appears friendly, his true motives remain unclear throughout the game. His most infamous act is the murder of Anastacia of Astora, the Fire Keeper of Firelink Shrine, an event that forces the player to pursue him to Anor Londo.",
        	    "Lautrec wields two Shotels, allowing some of his attacks to partially bypass shields. In Anor Londo he is accompanied by two allies, making the encounter considerably more dangerous. Luring him away from his companions or eliminating him quickly is often the safest strategy.",
        	    "/images/lautrec.jpg",
        	    3267
        	);
        
        Boss gapingDragon = new Boss(
        	    true,
        	    true,
        	    "Gaping Dragon",
        	    depths,
        	    "The Gaping Dragon was once a noble dragon, but its insatiable hunger twisted its body into a grotesque monstrosity. Over time, its endless appetite transformed it into a creature dominated by a massive maw, symbolizing the corrupting nature of greed. It now lurks within the Depths, feeding on anything unfortunate enough to wander into its lair.",
        	    "Although its appearance is intimidating, the Gaping Dragon is relatively slow and predictable. Cutting off its tail rewards the player with the Dragon King Greataxe, while staying near its sides helps avoid many of its frontal attacks. Defeating the Channeler found earlier in the Depths will also make the encounter significantly easier.",
        	    "/images/gaping-dragon.jpg",
        	    25000
        	);
        
		bossRepository.saveAll(List.of(
			    asylumDemon,
			    taurusDemon,
			    bellfryGargoyles,
			    moonlightButterfly,
			    capraDemon,
			    gapingDragon,
			    chaosWitchQuelaag,
			    ironGolem,
			    ornsteinSmough,
			    darkSunGwyndolin,
			    ceaselessDischarge,
			    demonFiresage,
			    centipedeDemon,
			    bedOfChaos,
			    sif,
			    seathTheScaleless,
			    gravelordNito,
			    crossbreedPriscilla,
			    gwynLordOfCinder,
			    havel,
			    lautrec
			));
    }
}