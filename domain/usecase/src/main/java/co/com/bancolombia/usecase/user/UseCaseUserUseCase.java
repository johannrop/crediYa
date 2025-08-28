package co.com.bancolombia.usecase.user;

import co.com.bancolombia.model.user.User;
import co.com.bancolombia.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class UseCaseUserUseCase {

    private final UserRepository userRepository;

    public void saveUser(User user){
        userRepository.saveUser(user);
    }

    public void deleteUser(String email) {
        userRepository.getByEmail(email);
    }
}
