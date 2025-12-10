package edu.wccnet.hsaghir.cps278_mp2_xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class IOCApp2 {

	public static void main(String[] args) {
		
		System.out.println("IOC App 2: ");
		
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
		
		Battle battle = context.getBean("battle", Battle.class);
		
		battle.fight();
		
		((ClassPathXmlApplicationContext) context).close();
	}
}
