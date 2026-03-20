package dikhsa.ebankservice;

import dikhsa.ebankservice.entities.BankAccount;
import dikhsa.ebankservice.repositories.BankAccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableFeignClients
public class EbankServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(EbankServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(BankAccountRepository bankAccountRepository) {
        return args -> {
        bankAccountRepository.save(BankAccount.builder().solde(2000).type(BankAccount.Type.CREDIT).customerId(1L).build());
        bankAccountRepository.save(BankAccount.builder().solde(3000).type(BankAccount.Type.DEBIT).customerId(1L).build());
        bankAccountRepository.save(BankAccount.builder().solde(4000).type(BankAccount.Type.CREDIT).customerId(2L).build());
        };
    }

}
