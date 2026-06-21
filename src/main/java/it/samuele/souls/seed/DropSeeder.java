package it.samuele.souls.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.samuele.souls.model.Area;
import it.samuele.souls.model.Boss;
import it.samuele.souls.model.Drop;
import it.samuele.souls.model.Enemy;
import it.samuele.souls.model.Item;
import it.samuele.souls.model.Soul;
import it.samuele.souls.repository.AreaRepository;
import it.samuele.souls.repository.BossRepository;
import it.samuele.souls.repository.DropRepository;
import it.samuele.souls.repository.EnemyRepository;
import it.samuele.souls.repository.ItemRepository;
import it.samuele.souls.repository.RingRepository;
import it.samuele.souls.repository.SoulRepository;

@Service
public class DropSeeder {

    @Autowired
    private DropRepository dropRepository;

    @Autowired
    private BossRepository bossRepository;

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private RingRepository ringRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private SoulRepository soulRepository;
    
    @Autowired
    private EnemyRepository enemyRepository;
    
    public void seed() {
        if (dropRepository.count() > 0) return;

        Enemy balderKnight = enemyRepository.findByName("Balder Knight");
        Enemy titaniteDemon = enemyRepository.findByName("Demon Titanite");
        Boss gapingDragon = bossRepository.findByName("Gaping Dragon");
        Boss ornsteinSmough = bossRepository.findByName("Ornstein & Smough");
        Boss centipedeDemon = bossRepository.findByName("Centipede Demon");
        Boss havel = bossRepository.findByName("Havel the Rock");
        Boss asylumDemon = bossRepository.findByName("Asylum Demon");
        Boss chaosWitchQuelaag = bossRepository.findByName("Chaos Witch Quelaag");
        Boss gwynLordOfCinder = bossRepository.findByName("Gwyn, Lord of Cinder");
        Boss moonlightButterfly = bossRepository.findByName("Moonlight Butterfly");
        Boss sif = bossRepository.findByName("Sif, the Grey Wolf");
        Boss darkSunGwyndolin = bossRepository.findByName("Dark Sun Gwyndolin");
        Boss capraDemon = bossRepository.findByName("Capra Demon");
        Boss ironGolem = bossRepository.findByName("Iron Golem");
        Boss crossbreedPriscilla = bossRepository.findByName("Crossbreed Priscilla");
        Boss taurusDemon = bossRepository.findByName("Taurus Demon");
        Boss bellfryGargoyles = bossRepository.findByName("Bellfry Gargoyles");

        Area paintedWorldOfAriamis = areaRepository.findByName("Painted World of Ariamis");
        Area tombOfGiants = areaRepository.findByName("Tombs of Giants");
        Area crystalCave = areaRepository.findByName("Crystal Cave");
        Area dukesArchives = areaRepository.findByName("Duke's Archive");
        Area darkrootGarden = areaRepository.findByName("Darkroot Garden");
        Area anorLondo = areaRepository.findByName("Anor Londo");
        Area blighttown = areaRepository.findByName("Blighttown");
        Area depths = areaRepository.findByName("Depths");
        Area newLondoRuins = areaRepository.findByName("New Londo Ruins");
        Area sensFortress = areaRepository.findByName("Sen's Fortress");
        Area undeadBurg = areaRepository.findByName("Undead Burg");
        Area greatHollow = areaRepository.findByName("The Great Hollow");
        Area lostIzalith = areaRepository.findByName("Lost Izalith");
        Area undeadParish = areaRepository.findByName("Undead Parish");
        Area valleyOfDrakes = areaRepository.findByName("Valley of Drakes");
        Area quelaagDomain = areaRepository.findByName("Quelaag's Domain");
        Area kilnOfTheFirstFlame = areaRepository.findByName("Kiln of the First Flame");
        Item titaniteShard = itemRepository.findByName("Titanite Shard");
        Item blighttownKey = itemRepository.findByName("Blighttown Key");
        Item humanity = itemRepository.findByName("Humanity");
        Item goldCoin = itemRepository.findByName("Gold Coin");
        Item annexKey = itemRepository.findByName("Annex Key");
        Item whiteTitaniteChunk = itemRepository.findByName("White Titanite Chunk");
        Item whiteTitaniteSlab = itemRepository.findByName("White Titanite Slab");
        Item blueTitaniteSlab = itemRepository.findByName("Blue Titanite Slab");
        Item twinklingTitanite = itemRepository.findByName("Twinkling Titanite");
        Item blueTitaniteChunk = itemRepository.findByName("Blue Titanite Chunk");
        Item archiveTowerGiantCellKey = itemRepository.findByName("Archive Tower Giant Cell Key");
        Item archiveTowerCellKey = itemRepository.findByName("Archive Tower Cell Key");
        Item archivePrisonExtraKey = itemRepository.findByName("Archive Prison Extra Key");
        Item archiveTowerGiantDoorKey = itemRepository.findByName("Archive Tower Giant Door Key");
        Item silverCoin = itemRepository.findByName("Silver Coin");
        Item titaniteChunk = itemRepository.findByName("Titanite Chunk");
        Item demonTitanite = itemRepository.findByName("Demon Titanite");
        Item lordVessel = itemRepository.findByName("Lordvessel");
        Item largeTitaniteShard = itemRepository.findByName("Large Titanite Shard");
        Item greenTitaniteShard = itemRepository.findByName("Green Titanite Shard");
        Item twinHumanities = itemRepository.findByName("Twin Humanities");
        Item keyToNewLondoRuins = itemRepository.findByName("Key to New Londo Ruins");
        Item sewerChamberKey = itemRepository.findByName("Sewer Chamber Key");
        Item keyToTheSeal = itemRepository.findByName("Key to the Seal");
        Item divineBlessing = itemRepository.findByName("Divine Blessing");
        Item pilgrimKey = itemRepository.findByName("Big Pilgrim's Key");
        Item blackFireBomb = itemRepository.findByName("Black Firebomb");
        Item goldPineResin = itemRepository.findByName("Gold Pine Resin");
        Item throwingKnife = itemRepository.findByName("Throwing Knife");
        Item basementKey = itemRepository.findByName("Basement Key");
        Item alluringSkull = itemRepository.findByName("Alluring Skull");
        Item bloomingPurpleMossClump = itemRepository.findByName("Blooming Purple Moss Clump");
        Item depthsKey = itemRepository.findByName("Key to the Depths");
        Item homewardBone = itemRepository.findByName("Homeward Bone");
        Item sacrificeRing = ringRepository.findByName("Ring of Sacrifice");
        Item covetousSilverSerpentRing = ringRepository.findByName("Covetous Silver Serpent Ring");
        Item wolfRing = ringRepository.findByName("Wolf Ring");
        Item fogRing = ringRepository.findByName("Fog Ring");
        Item hornetRing = ringRepository.findByName("Hornet Ring");
        Item sunsFirstborn = ringRepository.findByName("Ring of the Sun's Firstborn");
        Item leoRing = ringRepository.findByName("Leo Ring");
        Item hawkRing = ringRepository.findByName("Hawk Ring");
        Item evilEye = ringRepository.findByName("Ring of the Evil Eye");
        Item cloranthyRing = ringRepository.findByName("Cloranthy Ring");
        Item havelRing = ringRepository.findByName("Havel's Ring");
        Item steelProtection = ringRepository.findByName("Ring of Steel Protection");
        Item flameStoneplate = ringRepository.findByName("Flame Stoneplate Ring");
        Item thunderStoneplate = ringRepository.findByName("Thunder Stoneplate Ring");
        Item speckledStoneplate = ringRepository.findByName("Speckled Stoneplate Ring");
        Item bloodBiteRing = ringRepository.findByName("Bloodbite Ring");
        Item poisonBiteRing = ringRepository.findByName("Poisonbite Ring");
        Item orangeCharredRing = ringRepository.findByName("Orange Charred Ring");
        Item blueTearStone = ringRepository.findByName("Red Tearstone Ring");
        Item redTearStone = ringRepository.findByName("Blue Tearstone Ring");
        
        Soul gwynSoul = soulRepository.findByName ("Soul of Gwyn, Lord of Cinder");
        Soul moonlightButterflySoul = soulRepository.findByName ("Soul of the Moonlight Butterfly");
        Soul sifSoul = soulRepository.findByName("Soul of Sif");
        Soul gwyndolinSoul = soulRepository.findByName("Soul of Dark Sun Gwyndolin");
        Soul ironGolemSoul = soulRepository.findByName("Core of an Iron Golem");
        Soul ornsteinSoul = soulRepository.findByName("Soul of Ornstein");
        Soul smoughSoul = soulRepository.findByName("Soul of Smough");
        Soul crossbreedPriscillaSoul = soulRepository.findByName("Soul of Crossbreed Priscilla");
        Soul quelaagSoul = soulRepository.findByName("Soul of Quelaag");
        
        Drop gapingDragonDrop = new Drop(gapingDragon, blighttownKey, 1);
        Drop humanityPaintedWorldOfAriamisDrop = new Drop(humanity, paintedWorldOfAriamis, 1);
        Drop goldCoinPaintedWorldOfAriamisDrop = new Drop(goldCoin, paintedWorldOfAriamis, 1);
        Drop sacrificeRingPaintedWorldOfAriamisDrop = new Drop(sacrificeRing, paintedWorldOfAriamis, 1);
        Drop annexKeyDrop = new Drop(annexKey, paintedWorldOfAriamis, 1);
        Drop covetousSilverSerpentRingDrop = new Drop(covetousSilverSerpentRing, tombOfGiants, 1);
        Drop whiteTitaniteChunkTombOfGiantsDrop = new Drop(whiteTitaniteChunk, tombOfGiants, 3);
        Drop whiteTitaniteSlabTombOfGiantsDrop = new Drop(whiteTitaniteSlab, tombOfGiants, 1);
        Drop humanityTombOfGiantsDrop = new Drop(humanity, tombOfGiants, 1);
        Drop blueTitaniteSlabDrop = new Drop(blueTitaniteSlab, crystalCave, 1);
        Drop twinklingTitaniteCrystalCaveDrop = new Drop(twinklingTitanite, crystalCave, 1);
        Drop twinklingTitaniteDukesArchiveDrop = new Drop(twinklingTitanite, dukesArchives, 3);
        Drop blueTitaniteChunkDukesArchivesDrop = new Drop(blueTitaniteChunk, dukesArchives, 2);
        Drop archiveTowerGiantCellKeyDrop = new Drop(archiveTowerGiantCellKey, dukesArchives, 1);
        Drop archiveTowerCellKeyDrop = new Drop(archiveTowerCellKey, dukesArchives, 1);
        Drop archivePrisonExtraKeyDrop = new Drop(archivePrisonExtraKey, dukesArchives, 1);
        Drop archiveTowerGiantDoorKeyDrop = new Drop(archiveTowerGiantDoorKey, dukesArchives, 1);
        Drop wolfRingDrop = new Drop(wolfRing, darkrootGarden, 1);
        Drop fogRingDrop = new Drop(fogRing, darkrootGarden, 1);
        Drop hornetRingDrop = new Drop(hornetRing, darkrootGarden, 1);
        Drop twinklingTitaniteAnorLondoDrop = new Drop(twinklingTitanite, anorLondo, 1);
        Drop sunsFirstbornRingDrop = new Drop(sunsFirstborn, anorLondo, 1);
        Drop leoRingDrop = new Drop(ornsteinSmough, leoRing, 1);
        Drop hawkRingDrop = new Drop(hawkRing, anorLondo, 1);
        Drop silverCoinAnorLondoDrop = new Drop(silverCoin, anorLondo, 5);
        Drop goldCoinAnorLondoDrop = new Drop(goldCoin, anorLondo, 1);
        Drop titaniteChunkAnorLondoDrop = new Drop(titaniteChunk, anorLondo, 1);
        Drop demonTitaniteAnorLondoDrop = new Drop(demonTitanite, anorLondo, 4);
        Drop lordVesselDrop = new Drop(lordVessel, anorLondo, 1);
        Drop largeTitaniteShardBlighttownDrop = new Drop(largeTitaniteShard, blighttown, 2);
        Drop greenTitaniteShardBlighttownDrop = new Drop(greenTitaniteShard, blighttown, 1);
        Drop twinHumanitiesBlighttownDrop = new Drop(twinHumanities, blighttown, 1);
        Drop keyToNewLondoRuinsDrop = new Drop(keyToNewLondoRuins, blighttown, 1);
        Drop evilEyeDrop = new Drop(evilEye, depths, 1);
        Drop humanityDepthsDrop = new Drop(humanity, depths, 1);
        Drop sewerChamberKeyDepthsDrop = new Drop(sewerChamberKey, depths, 1);
        Drop keyToTheSealNewLondoRuinsDrop = new Drop(keyToTheSeal, newLondoRuins, 1);
        Drop divineBlessingSensFortressDrop = new Drop(divineBlessing, sensFortress, 1);
        Drop centipedeDemonDrop = new Drop(centipedeDemon, orangeCharredRing, 1);
        Drop havelRingDrop = new Drop(havel, havelRing, undeadBurg, 1);
        Drop blueTearStoneDrop = new Drop(blueTearStone, undeadBurg, 1);
        Drop dropAsylumDemon = new Drop(asylumDemon, pilgrimKey, 1);
        Drop cloranthyRingDrop = new Drop(cloranthyRing, greatHollow, 1);
        Drop ringSteelProtectionDrop = new Drop(steelProtection, sensFortress, 1);
        Drop flameStoneplateRingDrop = new Drop(flameStoneplate, sensFortress, 1);
        Drop thunderStoneplateRingDrop = new Drop(thunderStoneplate, sensFortress, 1);
        Drop speckledStoneplateRingDrop = new Drop(speckledStoneplate, lostIzalith, 1);
        Drop bloodBiteRingDrop = new Drop(bloodBiteRing, undeadParish, 1);
        Drop poisonBiteRingDrop = new Drop(poisonBiteRing, undeadParish, 1);
        Drop demonTitaniteSensFortressDrop = new Drop(demonTitanite, sensFortress, 6);
        Drop twinklingTitaniteGreatHollowDrop = new Drop(twinklingTitanite, greatHollow, 10);
        Drop humanityValleyOfDrakesDrop = new Drop(humanity, valleyOfDrakes, 1);
        Drop redTearStoneValleyOfDrakesDrop = new Drop(redTearStone, valleyOfDrakes, 1);
        Drop blackFireBombUndeadBurgDrop = new Drop(blackFireBomb, undeadBurg, 5);
        Drop goldPineResinUndeadBurgDrop = new Drop(goldPineResin, undeadBurg, 3);
        Drop humanityUndeadBurgDrop = new Drop(humanity, undeadBurg, 1);
        Drop throwingKnifeUndeadBurgDrop = new Drop(throwingKnife, undeadBurg, 10);
        Drop largeTitaniteShardSensFortressDrop = new Drop(largeTitaniteShard, sensFortress, 6);
        Drop basementKeyDrop = new Drop(basementKey, undeadParish, 1);
        Drop alluringSkullDropUndeadParish = new Drop(alluringSkull, undeadParish, 4);
        Drop humanityUndeadParishDrop = new Drop(humanity, undeadParish, 1);
        Drop largeTitaniteShardDepthsDrop = new Drop(largeTitaniteShard, depths, 1);
        Drop bloomingPurpleMossClumpDrop = new Drop( bloomingPurpleMossClump, blighttown, 3);
        Drop twinHumanitiesQuelaagDrop = new Drop(chaosWitchQuelaag, twinHumanities, quelaagDomain, 1);
        Drop quelaagSoulDrop = new Drop(chaosWitchQuelaag, quelaagSoul, quelaagDomain, 1);
        Drop gwynSoulDrop = new Drop(gwynLordOfCinder, gwynSoul, kilnOfTheFirstFlame, 1);
        Drop moonlightButterflySoulDrop = new Drop(moonlightButterfly, moonlightButterflySoul, darkrootGarden, 1);
        Drop sifSoulDrop = new Drop(sif, sifSoul, darkrootGarden, 1);
        Drop gwyndolinSoulDrop = new Drop(darkSunGwyndolin, gwyndolinSoul, anorLondo, 1);
        Drop humanityCapraDemonDrop = new Drop(capraDemon, humanity, undeadBurg, 1);
        Drop depthsKeyCapraDemonDrop = new Drop(capraDemon, depthsKey, undeadBurg, 1);
        Drop ironGolemSoulDrop = new Drop(ironGolem, ironGolemSoul, sensFortress, 1);
        Drop ornsteinSoulDrop = new Drop(ornsteinSmough, ornsteinSoul, anorLondo, 1);
        Drop smoughSoulDrop = new Drop(ornsteinSmough, smoughSoul, anorLondo, 1);
        Drop crossbreedPriscillaSoulDrop = new Drop(crossbreedPriscilla, crossbreedPriscillaSoul, paintedWorldOfAriamis, 1);
        Drop humanityTaurusDemonDrop = new Drop(taurusDemon, humanity, undeadBurg, 1);
        Drop homewardBoneTaurusDemonDrop = new Drop(taurusDemon, homewardBone, undeadBurg, 1);
        Drop dropBellfryGargoyles = new Drop(bellfryGargoyles, twinHumanities, undeadParish, 1);
        Drop balderKnightTitaniteShardUndeadParishDrop = new Drop (balderKnight, titaniteShard, undeadParish, 1);
        Drop demonTitaniteUndeadParishDrop = new Drop (titaniteDemon, demonTitanite, undeadParish, 1);
        
        dropRepository.saveAll(List.of(
            gapingDragonDrop,
            humanityPaintedWorldOfAriamisDrop,
            goldCoinPaintedWorldOfAriamisDrop,
            sacrificeRingPaintedWorldOfAriamisDrop,
            annexKeyDrop,
            covetousSilverSerpentRingDrop,
            whiteTitaniteChunkTombOfGiantsDrop,
            whiteTitaniteSlabTombOfGiantsDrop,
            humanityTombOfGiantsDrop,
            blueTitaniteSlabDrop,
            twinklingTitaniteCrystalCaveDrop,
            twinklingTitaniteDukesArchiveDrop,
            blueTitaniteChunkDukesArchivesDrop,
            archiveTowerGiantCellKeyDrop,
            archiveTowerCellKeyDrop,
            archivePrisonExtraKeyDrop,
            archiveTowerGiantDoorKeyDrop,
            wolfRingDrop,
            fogRingDrop,
            hornetRingDrop,
            twinklingTitaniteAnorLondoDrop,
            sunsFirstbornRingDrop,
            leoRingDrop,
            hawkRingDrop,
            silverCoinAnorLondoDrop,
            goldCoinAnorLondoDrop,
            titaniteChunkAnorLondoDrop,
            demonTitaniteAnorLondoDrop,
            lordVesselDrop,
            largeTitaniteShardBlighttownDrop,
            greenTitaniteShardBlighttownDrop,
            twinHumanitiesBlighttownDrop,
            keyToNewLondoRuinsDrop,
            evilEyeDrop,
            humanityDepthsDrop,
            sewerChamberKeyDepthsDrop,
            keyToTheSealNewLondoRuinsDrop,
            divineBlessingSensFortressDrop,
            centipedeDemonDrop,
            havelRingDrop,
            blueTearStoneDrop,
            dropAsylumDemon,
            cloranthyRingDrop,
            ringSteelProtectionDrop,
            flameStoneplateRingDrop,
            thunderStoneplateRingDrop,
            speckledStoneplateRingDrop,
            bloodBiteRingDrop,
            poisonBiteRingDrop,
            demonTitaniteSensFortressDrop,
            twinklingTitaniteGreatHollowDrop,
            humanityValleyOfDrakesDrop,
            redTearStoneValleyOfDrakesDrop,
            blackFireBombUndeadBurgDrop,
            goldPineResinUndeadBurgDrop,
            humanityUndeadBurgDrop,
            throwingKnifeUndeadBurgDrop,
            largeTitaniteShardSensFortressDrop,
            basementKeyDrop,
            alluringSkullDropUndeadParish,
            humanityUndeadParishDrop,
            largeTitaniteShardDepthsDrop,
            bloomingPurpleMossClumpDrop,
            twinHumanitiesQuelaagDrop,
            quelaagSoulDrop,
            gwynSoulDrop,
            moonlightButterflySoulDrop,
            sifSoulDrop,
            gwyndolinSoulDrop,
            humanityCapraDemonDrop,
            depthsKeyCapraDemonDrop,
            ironGolemSoulDrop,
            ornsteinSoulDrop,
            smoughSoulDrop,
            crossbreedPriscillaSoulDrop,
            humanityTaurusDemonDrop,
            homewardBoneTaurusDemonDrop,
            dropBellfryGargoyles,
            balderKnightTitaniteShardUndeadParishDrop,
            demonTitaniteUndeadParishDrop
        ));
    }
}