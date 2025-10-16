package fit.iuh;

import fit.iuh.models.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class XMLbasedConfiig {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        Employee empSetter = (Employee) context.getBean("employeeSetter");
        Employee empConstructor = (Employee) context.getBean("employeeConstructor");

        System.out.println("Setter: " + empSetter.getName() + " - " + empSetter.getAddress().getCity());
        System.out.println("Constructor: " + empConstructor.getName() + " - " + empConstructor.getAddress().getCity());


    }
}
