package dao.interfaces;

import models.Booking;
import models.User;

import java.util.List;

public interface UserDAO {
    User getUserById(String userId);

    void addUser(User user);

    List<User> getAllUsers();

    User getUserByPhone(String phone);

    User getUserByEmail(String email);

    List<Booking> getAllHistory(String userId);
}
