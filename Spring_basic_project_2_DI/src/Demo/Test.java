package Demo;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

public class Test {

	public static void main(String[] args) {
		
//		ApplicationContext con = new ClassPathXmlApplicationContext("applicationContext.xml");
//		Student s = (Student) con.getBean("s1");
//		s.viewdetails();
		
		BeanFactory fact = new XmlBeanFactory(new ClassPathResource("applicationContext.xml"));
		Student s = (Student) fact.getBean("s1");
		s.viewdetails();
	}
}


