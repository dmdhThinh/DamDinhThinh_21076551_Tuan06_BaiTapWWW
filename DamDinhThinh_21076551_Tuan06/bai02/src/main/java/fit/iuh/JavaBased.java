package fit.iuh;

import fit.iuh.models.Employee;
import fit.iuh.models.AppConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class JavaBased {

    public static void main(String[] args) {
        // Java-based configuration: use AppConfig class to define beans
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Employee empSetter = (Employee) context.getBean("employeeSetterAnno");
        Employee empConstructor = (Employee) context.getBean("employeeConstructorAnno");
        System.out.println("Java-based (Setter): " + empSetter.getName() + " - " + empSetter.getAddress().getCity());
        System.out.println("Java-based (Constructor): " + empConstructor.getName() + " - " + empConstructor.getAddress().getCity());
        context.close();
    }
}
