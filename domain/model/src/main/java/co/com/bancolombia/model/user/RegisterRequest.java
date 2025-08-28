package co.com.bancolombia.model.user;

import lombok.Builder;
import lombok.Value;

import java.math.BigDecimal;

@Value
@Builder(toBuilder = true)
public class RegisterRequest {
    String nombre;
    String apellido;
    String email;
    String documentoIdentidad;
    String telefono;
    String password;
    Integer idRol;
    BigDecimal salarioBase;
}