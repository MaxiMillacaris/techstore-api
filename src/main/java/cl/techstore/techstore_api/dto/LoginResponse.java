package cl.techstore.techstore_api.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private String token;
    private String tipo;
    private String expiracion;

    public LoginResponse(String token) {
        this.token = token;
        this.tipo = "Bearer";
        this.expiracion = "3600";
    }
}