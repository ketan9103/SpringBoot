package my.app2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
	public static void main(String[] args) {
		ApplicationContext ac = new ClassPathXmlApplicationContext("config.xml");
		Repository r = (Repository) ac.getBean("rop"); 
		System.out.println(r);
		 
		Service s = (Service) ac.getBean("sr");
		System.out.println(s);
		
		Controller ct = (Controller) ac.getBean("ctrl");
		System.out.println(ct);
	}

}
