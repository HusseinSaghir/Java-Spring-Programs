package edu.wccnet.hsaghir.cps278_mp2_xml;

import org.springframework.stereotype.Component;

@Component
public class LightningPower implements FightingPower {

	
	public String getFightingPowerDesc() {
		
		return "is casting a lightning spell";
	}

}
