package edu.wccnet.hsaghir.cps278_mp2_xml;

import org.springframework.stereotype.Component;

@Component
public class FireballPower implements FightingPower {

	
	public String getFightingPowerDesc() {
		
		return "is casting a fireball spell";
	}

}
