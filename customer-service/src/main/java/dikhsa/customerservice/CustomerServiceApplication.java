package dikhsa.customerservice;

import dikhsa.customerservice.entites.Customer;
import dikhsa.customerservice.repositories.CustomerRepository;
import dikhsa.customerservice.services.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner init(CustomerRepository customerRepository) {
        return args -> {
            if (customerRepository.findAll().isEmpty()){
                for (int i = 0; i < 10; i++){
                    customerRepository.save(
                            Customer.builder().name("Customer"+i).email("customer"+i+"@gmail.com")
                                    .build()
                    );

                    System.out.println("Customer"+i+" saved");
                }
            }
        };
    }

}
