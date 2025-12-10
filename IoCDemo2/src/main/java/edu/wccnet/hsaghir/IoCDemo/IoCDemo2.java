package edu.wccnet.hsaghir.IoCDemo;

import java.io.Closeable;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class IoCDemo2 {

	public static void main(String[] args) {
	
		
		ApplicationContext context = new ClassPathXmlApplicationContext("beanConfig2.xml");
		IBird bird = (IBird)context.getBean("bird");
		System.out.println(bird.getEatingHabit());
		
		((ClassPathXmlApplicationContext)context).close();
	}

}
