package DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class TokenResponse {


    @JsonProperty("access_token")
    private String accessToken;


    @JsonProperty("refresh_token")
    private String refreshToken;


    @JsonProperty("id_token")
    private String idToken;


    @JsonProperty("token_type")
    private String tokenType;


    @JsonProperty("expires_in")
    private Integer expiresIn;


    @JsonProperty("refresh_expires_in")
    private Integer refreshExpiresIn;


    @JsonProperty("session_state")
    private String sessionState;


    private String scope;


}