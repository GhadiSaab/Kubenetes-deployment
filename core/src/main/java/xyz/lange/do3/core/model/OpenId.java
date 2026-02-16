package xyz.lange.do3.core.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class OpenId {
    String access_token;
    String token_type;
    String refresh_token;
    int refresh_expires_in;
    int access_expires_in;
    String scope;
}



