package co.com.bancolombia.api;

import co.com.bancolombia.model.user.RegisterRequest;
import co.com.bancolombia.usecase.user.RegisterUserUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {
    private final RegisterUserUseCase registerUserUseCase;

    @Transactional
    public Mono<ServerResponse> registerUser(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(RegisterRequest.class)
            .flatMap(registerUserUseCase::register)
            .flatMap(user -> ServerResponse.status(HttpStatus.CREATED).bodyValue(user))
            .onErrorResume(error -> {
                error.printStackTrace();
                return ServerResponse.status(500).bodyValue("Error: " + error.getMessage());
            });
    }
}
