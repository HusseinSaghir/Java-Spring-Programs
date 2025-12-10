package edu.wccnet.hsaghir.cps278_mp2_xml;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "edu.wccnet.hsaghir.cps278_mp2_xml")

public class AppConfig {

@Bean
public FightingPower fireballPower() {
	return new FireballPower();
}

@Bean
public FightingPower lightningPower() {
	return new LightningPower();
}

@Bean
public BattleGround desertBattleGround() {
	return new DesertBattleGround();
}

@Bean
public BattleGround islandBattleGround() {
	return new IslandBattleGrounds();
}

@Bean
public Character character1() {
    return new Character("Scorpion", 100, 85, fireballPower());
}

@Bean
public Character character2() {
    return new Character("Raiden", 95, 90, lightningPower());
}

@Bean
public Battle battle() {
    return new Battle(character1(), character2(), desertBattleGround());
}

}
