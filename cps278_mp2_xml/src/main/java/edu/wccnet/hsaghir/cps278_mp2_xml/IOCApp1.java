package edu.wccnet.hsaghir.cps278_mp2_xml;

import edu.wccnet.hsaghir.cps278_mp2_xml.Battle;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;


public class IOCApp1 {
	
    public static void main( String[] args )
    {
System.out.println("IOC App 1: ");
        
       
		String configPath = System.getProperty("user.dir") + "/resources/beans.xml";
        ApplicationContext context = new FileSystemXmlApplicationContext(configPath);
        
    
        Battle battle = context.getBean("battle", Battle.class);
        battle.fight();
        
        
        ((FileSystemXmlApplicationContext) context).close();
        
      
    }
}
