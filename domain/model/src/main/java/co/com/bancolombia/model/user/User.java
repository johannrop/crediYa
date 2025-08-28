package co.com.bancolombia.model.user;
import lombok.*;

import java.math.BigInteger;
//import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class User {
    private Long id_usuario;
    private String name;
    private String lastname;
    private String email;
    private String documento;
    private String telefono;
    private Long id_rol;
    private BigInteger salario_base;
}
