package it.samuele.souls;
import java.util.List;

import org.springframework.boot.CommandLineRunner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import it.samuele.souls.seed.AreaSeeder;
import it.samuele.souls.seed.BossSeeder;
import it.samuele.souls.seed.DropSeeder;
import it.samuele.souls.seed.EnemySeeder;
import it.samuele.souls.seed.ItemSeeder;
import it.samuele.souls.seed.RingSeeder;
import it.samuele.souls.seed.SoulSeeder;
import it.samuele.souls.seed.SpawnSeeder;
import it.samuele.souls.seed.TradePostSeeder;
import it.samuele.souls.seed.UserSeeder;


@SpringBootApplication
public class SoulsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SoulsApplication.class, args);
	}
	
	@Bean
	CommandLineRunner runSeeders(
	        AreaSeeder areaSeeder,
	        UserSeeder userSeeder,
	        BossSeeder bossSeeder,
	        ItemSeeder itemSeeder,
	        RingSeeder ringSeeder,
	        EnemySeeder enemySeeder,
	        SpawnSeeder spawnSeeder,
	        DropSeeder dropSeeder,
	        SoulSeeder soulSeeder,
	        TradePostSeeder tradePostSeeder
	) {
	    return args -> {
	    		areaSeeder.seed();
	    		userSeeder.seed();
	    		bossSeeder.seed();
	    		itemSeeder.seed();
	    		ringSeeder.seed();
	    		enemySeeder.seed();
	    		soulSeeder.seed();
	    		spawnSeeder.seed();
	    		dropSeeder.seed();
	    		tradePostSeeder.seed();   		
	    };
	}
}

