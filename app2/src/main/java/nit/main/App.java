package nit.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import sbeans.WishMessageGenerator;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       FileSystemXmlApplicationContext ctx=new FileSystemXmlApplicationContext("src\\main\\java\\nit\\cfgs\\ApplicationContext.xml");
       Object obj=ctx.getBean("wmg");
       WishMessageGenerator generate=(WishMessageGenerator)obj;
       String result=generate.getMessage("param");
       System.out.println(result);
    }
}
