package it.samuele.souls.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.samuele.souls.model.Area;
import it.samuele.souls.model.Enemy;
import it.samuele.souls.model.Spawn;
import it.samuele.souls.repository.AreaRepository;
import it.samuele.souls.repository.EnemyRepository;
import it.samuele.souls.repository.SpawnRepository;

@Service
public class SpawnSeeder {

    @Autowired
    private SpawnRepository spawnRepository;

    @Autowired
    private AreaRepository areaRepository;

    @Autowired
    private EnemyRepository enemyRepository;

    public void seed() {
        if (spawnRepository.count() > 0) return;

        Enemy blackKnight = enemyRepository.findByName("Black Knight");
        Enemy titaniteDemon = enemyRepository.findByName("Titanite Demon");
        Enemy undeadSoldier = enemyRepository.findByName("Undead soldier");
        Enemy balderKnight = enemyRepository.findByName("Balder Knight");
        
        Area undeadBurg = areaRepository.findByName("Undead Burg");
        Area darkrootBasin = areaRepository.findByName("Darkroot Basin");
        Area undeadParish = areaRepository.findByName("Undead Parish");
        Area tombOfGiants = areaRepository.findByName("Tombs of Giants");
        Area kilnOfTheFirstFlame = areaRepository.findByName("Kiln of the First Flame");
        Area sensFortress = areaRepository.findByName("Sen's Fortress");
        Area anorLondo = areaRepository.findByName("Anor Londo");
        Area catacombs = areaRepository.findByName("Catacombs");
        Area lostIzalith = areaRepository.findByName("Lost Izalith");
        Area undeadAsylum = areaRepository.findByName("Undead Asylum");

        Spawn blackKnightUndeadBurgSpawn = new Spawn(blackKnight, undeadBurg, 800, "Sword", false);
        Spawn blackKnightDarkrootBasinSpawn = new Spawn(blackKnight, darkrootBasin, 1800, "Helberd", false);
        Spawn blackKnightUndeadParishSpawn = new Spawn(blackKnight, undeadParish, 800, "Greatsword", false);
        Spawn blackKnightTombOfGiantsSpawn = new Spawn(blackKnight, tombOfGiants, 1200, "Helberd", false);
        Spawn blackKnightKilnOfTheFirstFlameSpawn = new Spawn(blackKnight, kilnOfTheFirstFlame, 2000, "All weapons", true);

        Spawn titaniteDemonUndeadParishSpawn = new Spawn(titaniteDemon, undeadParish, 2000, "", false);
        Spawn titaniteDemonSensFortressSpawn = new Spawn(titaniteDemon, sensFortress, 2000, " x4", false);
        Spawn titaniteDemonAnorLondoSpawn = new Spawn(titaniteDemon, anorLondo, 5000, "", false);
        Spawn titaniteDemonCatacombsSpawn = new Spawn(titaniteDemon, catacombs, 2000, "", false);
        Spawn titaniteDemonLostIzalithSpawn = new Spawn(titaniteDemon, lostIzalith, 5000, "It's the only one who respawns", true);
        Spawn undeadSoldierUndeadBurgSpawn = new Spawn (undeadSoldier, undeadBurg, 80, "", true);
        Spawn undeadSoldierUndeadParishSpawn = new Spawn (undeadSoldier, undeadParish, 80, "", true);
        Spawn undeadSoldierUndeadAsylumSpawn = new Spawn (undeadSoldier, undeadAsylum, 150, "They drop 80 souls during the tutorial", true);
        Spawn balderKnightUndeadParishSpawn = new Spawn (balderKnight, undeadParish, 160, "", true);
        Spawn balderKnightSensFortressSpawn = new Spawn (balderKnight, sensFortress, 500, "", true);
        
        spawnRepository.saveAll(List.of(
            blackKnightUndeadBurgSpawn,
            blackKnightDarkrootBasinSpawn,
            blackKnightUndeadParishSpawn,
            blackKnightTombOfGiantsSpawn,
            blackKnightKilnOfTheFirstFlameSpawn,
            titaniteDemonUndeadParishSpawn,
            titaniteDemonSensFortressSpawn,
            titaniteDemonAnorLondoSpawn,
            titaniteDemonCatacombsSpawn,
            titaniteDemonLostIzalithSpawn,
            undeadSoldierUndeadBurgSpawn,
            undeadSoldierUndeadParishSpawn,
            undeadSoldierUndeadAsylumSpawn,
            balderKnightUndeadParishSpawn,
            balderKnightSensFortressSpawn
        ));
    }
}