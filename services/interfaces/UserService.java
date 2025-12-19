package services.interfaces;

import models.Booking;
import models.User;

import java.util.List;

public interface UserService {
    User createUser(String name, int age, String email, String phoneNumber, String location, String password);

    User loginWithPhoneNumber(String phone, String password);

    User loginWithEmail(String email, String password);

    List<Booking> getHistory(String userId);

    void addBookingToUserHistory(String userId, Booking booking);

    void updateUserName(String userId, String newName);

    void updateUserPhoneNumber(String userId, String newPhoneNumber);

    void updateUserEmail(String userId, String newEmail);

    void updateUserLocation(String userId, String newLocation);

    void updateUserPassword(String userId, String newPassword);
}
