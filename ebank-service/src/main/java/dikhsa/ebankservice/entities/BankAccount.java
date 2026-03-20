package dikhsa.ebankservice.entities;

import dikhsa.ebankservice.model.Customer;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.Date;

@Entity @NoArgsConstructor
@Getter
@Setter @Builder
@AllArgsConstructor
public class BankAccount {
    @Id @UuidGenerator(style = UuidGenerator.Style.RANDOM)
    private String id;
    private Date createdAccount = new Date();
    private double solde;
    private Type type;
    private Long customerId;
    @Transient
    private Customer customer;

    public enum Type{
        CREDIT, DEBIT
    }
}
