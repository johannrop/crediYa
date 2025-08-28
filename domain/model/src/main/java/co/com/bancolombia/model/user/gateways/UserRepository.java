package co.com.bancolombia.model.user.gateways;


import co.com.bancolombia.model.user.User;

import java.util.List;

public interface UserRepository {
    void saveUser(User user);
    User getByEmail(String email);
}
