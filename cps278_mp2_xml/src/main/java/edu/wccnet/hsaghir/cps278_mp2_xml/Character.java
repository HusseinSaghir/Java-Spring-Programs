package edu.wccnet.hsaghir.cps278_mp2_xml;



public class Character  {

	private String nameString;
	private int health;
	private int strength;
	private FightingPower fightingPower;
	
	
	public Character() {
		
	}


	public Character(String nameString, int health, int strength, FightingPower fightingPower) {
		super();
		this.nameString = nameString;
		this.health = health;
		this.strength = strength;
		this.fightingPower = fightingPower;
	}
	
	public void useFightingPower() {
		System.out.println(nameString + " " + fightingPower.getFightingPowerDesc());
	}


	public String getName() {
		return nameString;
	}


	public void setName(String nameString) {
		this.nameString = nameString;
	}


	public int getHealth() {
		return health;
	}


	public void setHealth(int health) {
		this.health = health;
	}


	public int getStrength() {
		return strength;
	}


	public void setStrength(int strength) {
		this.strength = strength;
	}


	public FightingPower getFightingPower() {
		return fightingPower;
	}


	public void setFightingPower(FightingPower fightingPower) {
		this.fightingPower = fightingPower;
	}


	@Override
	public String toString() {
		return "Character [nameString=" + nameString + ", health=" + health + ", strength=" + strength + "]";
	}
	
	

}
