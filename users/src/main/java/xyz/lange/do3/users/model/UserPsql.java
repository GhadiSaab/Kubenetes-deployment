package xyz.lange.do3.users.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@NoArgsConstructor
public class UserPsql extends PanacheEntityBase {
    @Id
    String id;
    String lastName;
    String firstName;

    String email;
    String password;
}
