package dikhsa.ebankservice.controllers;

import dikhsa.ebankservice.entities.BankAccount;
import dikhsa.ebankservice.services.BankAccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class BankAccountController {
    private final BankAccountService bankAccountService;
    public BankAccountController(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }
    @GetMapping("/accounts")
    public Iterable<BankAccount> getAllBankAccounts() {
        return bankAccountService.getAllBankAccounts();
    }
    @PostMapping("/accounts")
    public void saveBankAccount(@RequestBody BankAccount bankAccount) {
        bankAccountService.saveBankAccount(bankAccount);
    }

    @GetMapping("/accounts/{id}")
    public BankAccount findByCustomerId(@PathVariable String id) {
        return bankAccountService.getBankAccountById(id);
    }
}
