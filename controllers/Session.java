package controllers;

import models.User;

public class Session {
    private static Session session = new Session();
    private User currentUser = null;

    private Session() {
    }

    static Session getInstance() {
        if (session == null) {
            session = new Session();
        }
        return session;
    }

    void setCurrentUser(User user) {
        currentUser = user;
    }

    User getCurrentUser() {
        return currentUser;
    }
}
