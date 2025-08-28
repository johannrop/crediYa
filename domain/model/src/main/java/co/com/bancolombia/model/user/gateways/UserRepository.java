package co.com.bancolombia.model.user.gateways;


import co.com.bancolombia.model.user.User;

import java.util.List;

public interface UserRepository {
    void saveUser(User user);
    List<User> getAllUsers();
    User getByIdNumber (Long idNumber);
    User editUser (User user);
    void deleteUser (long Number);
}
