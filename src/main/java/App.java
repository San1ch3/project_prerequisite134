import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld bean =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println(bean.getMessage());

        var context = new AnnotationConfigApplicationContext(AppConfig.class);

        HelloWorld h1 = (HelloWorld) context.getBean("helloworld");
        HelloWorld h2 = (HelloWorld) context.getBean("helloworld");

        Cat c1 = (Cat) context.getBean("cat");
        Cat c2 = (Cat) context.getBean("cat");

        System.out.println(h1 == h2);
        System.out.println(c1 == c2);

        context.close();
    }
}