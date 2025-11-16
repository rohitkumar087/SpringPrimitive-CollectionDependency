package PTDandCTDExmp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ApplicationContext ac = new ClassPathXmlApplicationContext("config.xml");
		Student s = (Student) ac.getBean("bb");
		
		System.out.println(s.getName());
		System.out.println(s.getPhone());
		System.out.println(s.getAddress());
		System.out.println(s.getCourses());
	}

}
