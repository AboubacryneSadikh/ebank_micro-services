package dikhsa.ebankservice.repositories;

import dikhsa.ebankservice.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
    public Iterable<BankAccount> findByCustomerId(Long customerId);
}
