package dao;

import dao.interfaces.UserDAO;
import models.Booking;
import models.User;

import java.util.List;

public class UserDAOImp implements UserDAO {
    DataStore dataStore = DataStore.getInstance();

    @Override
    public User getUserById(String userId) {
        return dataStore.users.get(userId);
    }

    @Override
    public void addUser(User user) {
        dataStore.users.put(user.getUserId(), user);
    }

    @Override
    public List<User> getAllUsers() {
        return dataStore.users.values().stream().toList();
    }

    @Override
    public User getUserByPhone(String phone) {
        for(User user: dataStore.users.values()) {
            if(user.getUserPhoneNumber().equalsIgnoreCase(phone)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public User getUserByEmail(String email) {
        for(User user: dataStore.users.values()) {
            if(user.getUserEmail().equalsIgnoreCase(email)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public List<Booking> getAllHistory(String userId) {
        return dataStore.users.get(userId).getUserBookingHistory();
    }
}
