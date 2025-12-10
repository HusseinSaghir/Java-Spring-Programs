package edu.wccnet.hsaghir.cps278_mp2_xml;

import org.springframework.stereotype.Component;


@Component
public class DesertBattleGround implements BattleGround {

	public String getBattleGroundDesc() {
		
		
		return "In the hot dry desert sands";
	}

}
