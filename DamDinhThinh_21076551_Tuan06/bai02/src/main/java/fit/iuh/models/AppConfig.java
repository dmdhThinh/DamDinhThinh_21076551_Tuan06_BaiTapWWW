package fit.iuh.models;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "fit.iuh.models")
public class AppConfig {
    // Bean sử dụng setter injection
    @Bean(name = "addressSetterAnno")
    public Address addressSetter() {
        Address address = new Address("Da Nang", "DN", "Vietnam");
        return address;
    }

    // Bean sử dụng constructor injection
    @Bean(name = "addressConstructorAnno")
    public Address addressConstructor() {
        return new Address("Hue", "TTH", "Vietnam");
    }

    @Bean(name = "employeeSetterAnno")
    public Employee employeeSetter(@Qualifier("addressSetterAnno") Address addressSetterAnno) {
        return new Employee(3, "Le Van C", addressSetterAnno);
    }

    @Bean(name = "employeeConstructorAnno")
    public Employee employeeConstructor(@Qualifier("addressConstructorAnno") Address addressConstructorAnno) {
        return new Employee(4, "Pham Thi D", addressConstructorAnno);
    }
}
