package co.com.bancolombia.usecase.user;

import co.com.bancolombia.model.user.RegisterRequest;
import co.com.bancolombia.model.user.User;
import co.com.bancolombia.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class RegisterUserUseCase {
    
    private final UserRepository userRepository;
    
    public Mono<User> register(RegisterRequest request) {
        return userRepository.findByEmail(request.getEmail())
            .hasElement()
            .flatMap(exists -> {
                if (exists) {
                    return Mono.error(new RuntimeException("Email already exists"));
                }
                
                User user = User.builder()
                    .nombre(request.getNombre())
                    .apellido(request.getApellido())
                    .email(request.getEmail())
                    .documentoIdentidad(request.getDocumentoIdentidad())
                    .telefono(request.getTelefono())
                    .password(request.getPassword()) // En producción: hashear
                    .idRol(request.getIdRol())
                    .salarioBase(request.getSalarioBase())
                    .build();
                    
                return userRepository.save(user);
            });
    }
}