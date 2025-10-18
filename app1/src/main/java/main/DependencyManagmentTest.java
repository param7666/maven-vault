package main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import sbeans.WishMessageGenerator;

public class DependencyManagmentTest {
	public static void main(String[] args) {
		FileSystemXmlApplicationContext cnt=new FileSystemXmlApplicationContext("src\\main\\java\\cfgs\\ApplicationContext.xml");
		Object obj=cnt.getBean("wmg");
		WishMessageGenerator generate=(WishMessageGenerator)obj;
		String result=generate.generateMessage("Param");
		System.out.println(result);
	}
}
