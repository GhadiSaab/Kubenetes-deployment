package xyz.lange.do3.core.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class User {
    String id;
    String lastName;
    String firstName;

    String email;
    String password;
}
