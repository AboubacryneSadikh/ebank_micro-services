package dikhsa.ebankservice.services;

import dikhsa.ebankservice.entities.BankAccount;
import dikhsa.ebankservice.feign.CustomerRestClient;
import dikhsa.ebankservice.model.Customer;
import dikhsa.ebankservice.repositories.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
public class BankAccountService {
    public final BankAccountRepository bankAccountRepository;
    public BankAccountService(BankAccountRepository bankAccountRepository, CustomerRestClient customerRestClient) {
        this.bankAccountRepository = bankAccountRepository;
        this.customerRestClient = customerRestClient;
    }
    private final CustomerRestClient customerRestClient;

    public Iterable<BankAccount> getAllBankAccounts() {
       return bankAccountRepository.findAll();
    }
    public void saveBankAccount(BankAccount bankAccount) {
        try {
            Customer customer = customerRestClient.getCustomerById(bankAccount.getCustomerId());
            bankAccountRepository.save(bankAccount);
        }catch (Exception e){
            throw new RuntimeException("Customer not found");
        }
    }

    public BankAccount getBankAccountById(String id) {
        BankAccount bankAccount = bankAccountRepository.findById(id).orElseThrow(()-> new RuntimeException("BankAccount not found"));
        bankAccount.setCustomer(customerRestClient.getCustomerById(bankAccount.getCustomerId()));
        return bankAccount;
    }
}
