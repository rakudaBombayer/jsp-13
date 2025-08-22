package listener; 


import jakarta.servlet.ServletContextAttributeEvent;
import jakarta.servlet.ServletContextAttributeListener;

//@WebListener
public class NoAppScopeListener implements ServletContextAttributeListener {
	
	
	
		
		public void attributeAdded(ServletContextAttributeEvent scae) {
			System.out.println("アプリケーションスコープは利用が禁止です！！");
		}
		public void attributeRemoved(ServletContextAttributeEvent scae) {}
		public void attributeReplaced(ServletContextAttributeEvent scae) {}

	
	
}