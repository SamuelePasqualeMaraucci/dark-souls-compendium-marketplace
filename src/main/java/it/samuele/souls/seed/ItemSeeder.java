package it.samuele.souls.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.samuele.souls.model.Item;
import it.samuele.souls.repository.ItemRepository;

@Service
public class ItemSeeder {

    @Autowired
    private ItemRepository itemRepository;

    public void seed() {
    	
        if (itemRepository.count() > 0) return;
        
        Item annexKey = new Item(
        	    "Annex Key",
        	    "Key to the Annex in the Painted World of Ariamis. Within the cold, painted world lies a structure resembling an ancient cathedral. The Annex serves as its forgotten storehouse.",
        	    "/images/annex-key.png",
        	    true,
        	    false,
        	    0
        	);

        	Item whiteTitaniteChunk = new Item(
        	    "White Titanite Chunk",
        	    "Titanite chunk used to reinforce weapons. White Titanite is imbued with powerful divine energy. Reinforces Divine weapons to +9 and Occult weapons to +4. Since these chunks were discovered in Lordran, many have sought the Legendary Slabs. But could they be nothing more than a myth?",
        	    "/images/white-titanite-chunk.png",
        	    false,
        	    false,
        	    2
        	);

        	Item whiteTitaniteSlab = new Item(
        	    "White Titanite Slab",
        	    "White Titanite Slab used to reinforce weapons. The Legendary Slabs were once the domain of the gods. Reinforces Divine weapons to +10 and Occult weapons to +5. These slabs are relics of an unnamed blacksmith deity who forged weapons for the gods. Weapons reinforced with this slab become rare legendary arms.",
        	    "/images/white-titanite-slab.png",
        	    false,
        	    false,
        	    2
        	);

        	Item blueTitaniteSlab = new Item(
        	    "Blue Titanite Slab",
        	    "Blue Titanite Slab used to reinforce weapons. The Legendary Slabs were once the domain of the gods. Reinforces Magic weapons to +10 and Enchanted weapons to +5. These slabs are relics of an unnamed blacksmith deity who forged weapons for the gods. Weapons reinforced with this slab become rare legendary arms.",
        	    "/images/blue-titanite-slab.png",
        	    false,
        	    false,
        	    2
        	);

        	Item blueTitaniteChunk = new Item(
        	    "Blue Titanite Chunk",
        	    "Titanite chunk used to reinforce weapons. Blue Titanite contains powerful magical energy. Reinforces Magic weapons to +9 and Enchanted weapons to +4. Since these chunks were discovered in Lordran, many have sought the Legendary Slabs. But could they be nothing more than a myth?",
        	    "/images/blue-titanite-chunk.png",
        	    false,
        	    false,
        	    2
        	);

        	Item archiveTowerGiantCellKey = new Item(
        	    "Archive Tower Giant Cell Key",
        	    "Key to the giant cell beneath the Duke's Archives tower. Countless maidens were once imprisoned within this enormous cell, though only a few remain. They struggle to maintain their sanity while the twisted failures of Seath's experiments writhe nearby.",
        	    "/images/archive-tower-giant-cell-key.png",
        	    true,
        	    false,
        	    0
        	);

        	Item archiveTowerCellKey = new Item(
        	    "Archive Tower Cell Key",
        	    "Key to a prison cell within the Duke's Archives tower. Once a repository of priceless tomes and letters, the tower became a prison after Seath descended into madness. Deep below lie the horrifying 'mistakes' born from his experiments.",
        	    "/images/archive-tower-cell-key.png",
        	    true,
        	    false,
        	    0
        	);

        	Item archivePrisonExtraKey = new Item(
        	    "Archive Prison Extra Key",
        	    "A spare key for one of the prison cells in the Duke's Archives. The serpent men appear to have been careless, as several keys capable of opening the prison cells can be found throughout the tower.",
        	    "/images/archive-prison-extra-key.png",
        	    true,
        	    false,
        	    0
        	);

        	Item archiveTowerGiantDoorKey = new Item(
        	    "Archive Tower Giant Door Key",
        	    "Key to the enormous door leading out of the upper levels of the prison tower. Its design bears little resemblance to a prison key, perhaps because the tower was once a repository of valuable knowledge rather than a place of confinement.",
        	    "/images/archive-tower-giant-door-key.png",
        	    true,
        	    false,
        	    0
        	);

        	Item watchtowerBasementKey = new Item(
        	    "Watchtower Basement Key",
        	    "Key to the basement of the watchtower in the Undead Burg. The basement is a stone prison cell. Rumors speak of a hero who became Undead and was locked away there by a dear friend. For his own good, of course.",
        	    "/images/watch-tower-basement-key.png",
        	    true,
        	    false,
        	    0
        	);
        
        	Item silverCoin = new Item(
        		    "Silver Coin",
        		    "A silver coin bearing the likeness of the legendary King Rendal. Even coins of great value in the world of men hold little worth in Lordran, where souls serve as currency. Those who dream of returning to the outside world often keep such coins close at hand.",
        		    "/images/silver-coin.png",
        		    false,
        		    true,
        		    0
        		);

        		Item goldCoin = new Item(
        		    "Gold Coin",
        		    "A gold coin depicting Father Lloyd and his radiant white halo. Even coins of great value in the world of men hold little worth in Lordran, where souls serve as currency. Those who dream of returning to the outside world often keep such coins close at hand.",
        		    "/images/gold-coin.png",
        		    false,
        		    true,
        		    0
        		);

        		Item titaniteChunk = new Item(
        		    "Titanite Chunk",
        		    "Titanite chunk used to reinforce weapons. It cannot be found outside Lordran. Reinforces standard weapons to +14 and Crystal and Lightning weapons to +4. Since these chunks were discovered in Lordran, many have sought the Legendary Slabs. But could they be nothing more than a myth?",
        		    "/images/titanite-chunk.png",
        		    false,
        		    false,
        		    2
        		);

        		Item lordVessel = new Item(
        		    "Lordvessel",
        		    "The Lordvessel is bestowed upon the Chosen Undead destined to succeed Lord Gwyn. It grants the ability to warp between bonfires. To open the final path, place the vessel upon the Firelink Altar and fill it with powerful souls.",
        		    "/images/lord-vessel.png",
        		    true,
        		    false,
        		    6
        		);

        		Item bloomingPurpleMossClump = new Item(
        		    "Blooming Purple Moss Clump",
        		    "A flowering moss clump with potent medicinal properties. Reduces poison and toxin buildup while restoring health. Toxin is a far deadlier form of poison that can quickly lead to death. Ordinary moss clumps are ineffective against toxins, and lacking one may prove fatal.",
        		    "/images/blooming-purple-moss-clump.png",
        		    false,
        		    false,
        		    0
        		);

        		Item keyToNewLondoRuins = new Item(
        		    "Key to New Londo Ruins",
        		    "Key to the iron bars separating New Londo Ruins from the Valley of Drakes. The ruins were long considered inaccessible, as cursed ghosts threatened both body and soul, while legends spoke of a terrible Darkness sealed within.",
        		    "/images/key-to-new-londo-ruins.png",
        		    true,
        		    false,
        		    0
        		);

        		Item sewerChamberKey = new Item(
        		    "Sewer Chamber Key",
        		    "Key to a sewer chamber within the Depths. Every community has its share of individuals consumed by greed. If such people were transformed into Undead and cast into the Depths, would they come to regret their actions? Use this key and find out.",
        		    "/images/sewer-chamber-key.png",
        		    true,
        		    false,
        		    0
        		);

        		Item keyToTheSeal = new Item(
        		    "Key to the Seal",
        		    "The key to the floodgates of New Londo, which seal away the Four Kings who fell to the Dark. The Sealers flooded New Londo to banish the Darkwraiths and contain the Four Kings. It was a heartbreaking decision, made with the knowledge that countless lives and a thriving culture would be lost. The victims now wander the ruins as ghosts.",
        		    "/images/key-to-the-seal.png",
        		    true,
        		    false,
        		    0
        		);

        		Item alluringSkull = new Item(
        		    "Alluring Skull",
        		    "A skull filled with faintly lingering souls. Throw it to shatter the skull and scatter the souls, attracting certain types of enemies. Souls are concentrated life itself, and Hollows, forever craving vitality, are drawn to their power. Not effective against all enemies.",
        		    "/images/alluring-skull.png",
        		    false,
        		    true,
        		    0
        		);

        		Item basementKey = new Item(
        		    "Basement Key",
        		    "Opens the narrow passage leading beneath the great bridge in the Undead Burg. The Lower Undead Burg is a dangerous place. Beware of cunning thieves and the feral dogs that serve the Capra Demon.",
        		    "/images/basement-key.png",
        		    true,
        		    false,
        		    0
        		);
        
        		
        		Item divineBlessing = new Item(
        			    "Divine Blessing",
        			    "Holy water blessed by the Goddess Gwynevere. Fully restores HP and cures all status ailments. Gwynevere, the Goddess of Sunlight and daughter of the great Lord Gwyn, is revered by many as a symbol of abundance and fertility.",
        			    "/images/divine-blessing.png",
        			    false,
        			    true,
        			    0
        			);

        			Item throwingKnife = new Item(
        			    "Throwing Knife",
        			    "A small throwing knife. Deals damage when hurled at enemies. Most weapons and tools reveal their true worth only in the hands of a skilled user. Experience and perseverance are the path to true strength.",
        			    "/images/throwing-knife.png",
        			    false,
        			    true,
        			    0
        			);

        			Item goldPineResin = new Item(
        			    "Gold Pine Resin",
        			    "Applies lightning damage to the equipped weapon for a limited time. A favorite tool among hunters facing creatures vulnerable to lightning.",
        			    "/images/gold-pine-resin.png",
        			    false,
        			    true,
        			    0
        			);

        			Item homewardBone = new Item(
        			    "Homeward Bone",
        			    "Returns the Undead to the last bonfire rested at without losing souls or humanity. A bone belonging to an Undead who returned from a long and arduous journey.",
        			    "/images/homeward-bone.png",
        			    false,
        			    true,
        			    0
        			);

        			Item depthsKey = new Item(
        			    "Key to the Depths",
        			    "Key that unlocks access to the Depths beneath the Undead Burg. The lower districts hide dangers far greater than those found above.",
        			    "/images/dephts-key.png",
        			    true,
        			    false,
        			    0
        			);

        			Item pilgrimKey = new Item(
        			    "Big Pilgrim's Key",
        			    "Key to the main gate of the Undead Asylum. It allows the Chosen Undead to escape the asylum and begin their journey across Lordran.",
        			    "/images/pilgrim-key.png",
        			    true,
        			    false,
        			    0
        			);

        			Item twinHumanities = new Item(
        			    "Twin Humanities",
        			    "Consume to gain two Humanity. Twin Humanities are often found together, as if two souls remained linked even after death.",
        			    "/images/twin-humanities.png",
        			    false,
        			    true,
        			    0
        			);

        			Item blighttownKey = new Item(
        			    "Blighttown Key",
        			    "Key that opens the gate leading from the Depths into Blighttown. Beyond lies a dangerous settlement built above a poisonous swamp.",
        			    "/images/blighttown-key.png",
        			    true,
        			    false,
        			    0
        			);

        			Item humanity = new Item(
        			    "Humanity",
        			    "A fragment of the Dark Soul. Consuming it strengthens the Undead's essence, restoring human form, increasing item discovery, and allowing bonfires to be kindled further. Humanity also serves as a connection between worlds, enabling cooperation and invasion.",
        			    "/images/humanity.png",
        			    false,
        			    true,
        			    0
        			);
        			
      
        			Item blackFireBomb = new Item(
        				    "Black Firebomb",
        				    "A powerful ceramic bomb filled with black powder. Explodes upon impact, dealing massive fire damage. Fire damage differs from physical damage and is particularly effective against beasts, creatures of flesh, and other enemies vulnerable to flame.",
        				    "/images/black-fire-bomb.png",
        				    false,
        				    true,
        				    0
        				);

        				Item demonTitanite = new Item(
        				    "Demon Titanite",
        				    "A rare titanite used to reinforce unique weapons forged from the souls of powerful beings. Reinforces special weapons up to +5. Demon Titanite is primarily obtained by defeating Titanite Demons, creatures born from the remains of a failed creation.",
        				    "/images/demon-titanite.png",
        				    false,
        				    false,
        				    2
        				);

        				Item largeTitaniteShard = new Item(
        				    "Large Titanite Shard",
        				    "Large shard of titanite used to reinforce weapons. A common reinforcement material among skilled blacksmiths. Reinforces standard weapons beyond +5 and serves as a stepping stone toward more powerful upgrades.",
        				    "/images/large-titanite-shard.png",
        				    false,
        				    false,
        				    2
        				);

        				Item twinklingTitanite = new Item(
        				    "Twinkling Titanite",
        				    "Titanite imbued with a uniquely powerful energy. Reinforces special weapons and armor that cannot normally be upgraded, up to +5. It is said that this titanite gained its mysterious properties after being separated from a Legendary Slab, though the truth remains unknown.",
        				    "/images/twinkling-titanite.png",
        				    false,
        				    false,
        				    2
        				);

        				Item greenTitaniteShard = new Item(
        				    "Green Titanite Shard",
        				    "Titanite shard imbued with a special energy. Used to reinforce Magic, Divine, and Fire weapons up to +5. Titanite shards are fragments of the Legendary Slabs, and blacksmiths embed them into weapons to enhance their power.",
        				    "/images/green-titanite-shard.png",
        				    false,
        				    false,
        				    2
        				);

        				Item titaniteShard = new Item(
        				    "Titanite Shard",
        				    "A shard of titanite used to reinforce weapons. The most common form of titanite. Reinforces standard weapons up to +5. Titanite shards are fragments of the Legendary Slabs and are embedded into weapons to strengthen them.",
        				    "/images/titanite-shard.png",
        				    false,
        				    false,
        				    2
        				);
        			
		itemRepository.saveAll(List.of(
			    pilgrimKey,
			    archiveTowerCellKey,
			    lordVessel,
			    titaniteChunk,
			    humanity,
			    homewardBone,
			    twinHumanities,
			    depthsKey,
			    blighttownKey,
			    blackFireBomb,
			    goldPineResin,
			    throwingKnife,
			    demonTitanite,
			    divineBlessing,
			    largeTitaniteShard,
			    twinklingTitanite,
			    basementKey,
			    watchtowerBasementKey,
			    alluringSkull,
			    keyToTheSeal,
			    sewerChamberKey,
			    keyToNewLondoRuins,
			    bloomingPurpleMossClump,
			    greenTitaniteShard,
			    goldCoin,
			    silverCoin,
			    archiveTowerGiantDoorKey,
			    archivePrisonExtraKey,
			    archiveTowerGiantCellKey,
			    blueTitaniteChunk,
			    blueTitaniteSlab,
			    whiteTitaniteSlab,
			    whiteTitaniteChunk,
			    annexKey,
			    titaniteShard
			));
		}
    }
    