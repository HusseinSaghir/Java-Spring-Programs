package edu.wccnet.hsaghir.cps278_mp2_xml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class JavaConfigApp {

	public static void main(String[] args) {
		System.out.println("Java Config App: ");
		
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		Battle battle = context.getBean("battle", Battle.class);
		
		battle.fight();
		
		((AnnotationConfigApplicationContext) context).close();
	}
}
