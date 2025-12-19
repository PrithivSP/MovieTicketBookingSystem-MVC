package services;

import dao.UserDAOImp;
import dao.interfaces.UserDAO;
import models.Booking;
import models.User;
import services.interfaces.UserService;
import utils.ValidationUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class UserServiceImp implements UserService {

    private final UserDAO userDao = new UserDAOImp();

    @Override
    public User createUser(String name, int age, String email, String phoneNumber, String location, String password) {

        if (!ValidationUtils.isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException("Invalid phone number format.");
        }
        if (!ValidationUtils.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        if (!ValidationUtils.isValidPassword(password)) {
            throw new IllegalArgumentException("Password does not meet the required rules.");
        }

        // 4️⃣ Business validation – uniqueness checks (using DAO)
        if (userDao.getUserByPhone(phoneNumber) != null) {
            throw new IllegalArgumentException("Phone number is already registered.");
        }
        if (userDao.getUserByEmail(email) != null) {
            throw new IllegalArgumentException("Email is already registered.");
        }

        User user = new User(
                UUID.randomUUID().toString(),
                name,
                phoneNumber,
                age,
                email,
                location,
                password,
                new ArrayList<>()
                );

        userDao.addUser(user);
        return user;
    }

    @Override
    public User loginWithPhoneNumber(String phone, String password) {
        if (phone != null) {
            phone = phone.trim();
        }
        if (password != null) {
            password = password.trim();
        }

        if (phone == null || phone.isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }

        if (!ValidationUtils.isValidPhone(phone)) {
            throw new IllegalArgumentException("Invalid phone number format.");
        }


        User user = userDao.getUserByPhone(phone);
        if (user == null) {
            throw new IllegalArgumentException("No account found for this phone number.");
        }

        if (!user.getUserPasswordHash().equals(password)) {
            throw new IllegalArgumentException("Incorrect password.");
        }

        return user;
    }

    @Override
    public User loginWithEmail(String email, String password) {
        if (email != null) {
            email = email.trim();
        }
        if (password != null) {
            password = password.trim();
        }

        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }

        if (!ValidationUtils.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format.");
        }

        User user = userDao.getUserByEmail(email);
        if (user == null) {
            throw new IllegalArgumentException("No account found for this email.");
        }

        if (!user.getUserPasswordHash().equals(password)) {
            throw new IllegalArgumentException("Incorrect password.");
        }


        return user;
    }

    @Override
    public List<Booking> getHistory(String userId) {
        return userDao.getAllHistory(userId);
    }

    @Override
    public void addBookingToUserHistory(String userId, Booking booking) {
        userDao.getUserById(userId).addUserBookingHistory(booking);
    }

    @Override
    public void updateUserName(String userId, String newName) {
        userDao.getUserById(userId).setUserName(newName);
    }

    @Override
    public void updateUserPhoneNumber(String userId, String newPhoneNumber) {
        userDao.getUserById(userId).setUserPhoneNumber(newPhoneNumber);
    }

    @Override
    public void updateUserEmail(String userId, String newEmail) {
        userDao.getUserById(userId).setUserEmail(newEmail);
    }

    @Override
    public void updateUserLocation(String userId, String newLocation) {
        userDao.getUserById(userId).setUserLocation(newLocation);
    }

    @Override
    public void updateUserPassword(String userId, String newPassword) {
        userDao.getUserById(userId).setUserPasswordHash(newPassword);
    }
}
