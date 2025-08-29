package co.com.bancolombia.usecase.user;

import co.com.bancolombia.model.user.RegisterRequest;
import co.com.bancolombia.model.user.User;
import co.com.bancolombia.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class RegisterUserUseCase {

    private final UserRepository userRepository;

    public Mono<User> register(RegisterRequest request) {
        if (request.getSalarioBase().compareTo(BigDecimal.ZERO) <= 0 || 
            request.getSalarioBase().compareTo(new BigDecimal("70001")) >= 0) {
            return Mono.error(new RuntimeException("El salario debe ser mayor a $0 y menor a $70000"));
        }
        
        return userRepository.findByEmail(request.getEmail())
                .hasElement()
                .flatMap(emailExists -> {
                    if (emailExists) {
                        return Mono.error(new RuntimeException("El correo ya esta registrado."));
                    }
                    
                    return userRepository.findByDocumentoIdentidad(request.getDocumentoIdentidad())
                            .hasElement()
                            .flatMap(docExists -> {
                                if (docExists) {
                                    return Mono.error(new RuntimeException("El documento de identidad ya existe."));
                                }
                                
                                User user = User.builder()
                                        .nombre(request.getNombre())
                                        .apellido(request.getApellido())
                                        .email(request.getEmail())
                                        .documentoIdentidad(request.getDocumentoIdentidad())
                                        .telefono(request.getTelefono())
                                        .idRol(request.getIdRol())
                                        .salarioBase(request.getSalarioBase())
                                        .build();
                                        
                                return userRepository.save(user);
                            });
                });
    }
}