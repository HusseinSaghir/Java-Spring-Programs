package edu.wccnet.hsaghir.cps278_mp2_xml;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Battle {

	@Autowired
	@Qualifier("character1")
	private Character character1;
	
	@Autowired
	@Qualifier("character2")
	private Character character2;
	
	@Autowired
	@Qualifier("islandBattleGround")
	private BattleGround battleGround;
	
	public Battle() {
		//Just the default constructor
	}

	public Battle(Character character1, Character character2, BattleGround battleGround) {
		super();
		this.character1 = character1;
		this.character2 = character2;
		this.battleGround = battleGround;
	}
	
	public void fight() {
		System.out.println(battleGround.getBattleGroundDesc() 
				+ ", " + character1.getName() + " and " + character2.getName() + " are fighting.");
		
		character1.useFightingPower();
		character2.useFightingPower();
		
		System.out.println("The battle is spectacular!!!\n");
	}

	public Character getCharacter1() {
		return character1;
	}

	public void setCharacter1(Character character1) {
		this.character1 = character1;
	}

	public Character getCharacter2() {
		return character2;
	}

	public void setCharacter2(Character character2) {
		this.character2 = character2;
	}

	public BattleGround getBattleGround() {
		return battleGround;
	}

	public void setBattleGround(BattleGround battleGround) {
		this.battleGround = battleGround;
	}
	
	
}
