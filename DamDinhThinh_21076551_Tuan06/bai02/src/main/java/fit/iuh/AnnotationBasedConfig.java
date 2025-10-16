package fit.iuh;

import fit.iuh.models.AppConfig;
import fit.iuh.models.Employee;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationBasedConfig {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext javaContext = new AnnotationConfigApplicationContext(AppConfig.class);
        Employee empSetterAnno = (Employee) javaContext.getBean("employeeSetterAnno");
        Employee empConstructorAnno = (Employee) javaContext.getBean("employeeConstructorAnno");
        System.out.println("Java-based (Setter): " + empSetterAnno.getName() + " - " + empSetterAnno.getAddress().getCity());
        System.out.println("Java-based (Constructor): " + empConstructorAnno.getName() + " - " + empConstructorAnno.getAddress().getCity());
    }
}
