package dikhsa.ebankservice.model;

import lombok.*;

@AllArgsConstructor @Getter
@Setter
@NoArgsConstructor
public class Customer {
    private Long id;
    private String name;
    private String email;
}
