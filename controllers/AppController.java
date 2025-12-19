package controllers;


import models.User;
import services.*;
import services.interfaces.*;
import views.*;

public class AppController {

    public void start() {

        // services
        UserService userService = new UserServiceImp();
        MovieService movieService = new MovieServiceImp();
        TheaterService theaterService = new TheaterServiceImp();
        ShowService showService = new ShowServiceImp();
        BookingService bookingService = new BookingServiceImp();

        // views
        UserView userView = new UserView();
        BrowsingView browsingView = new BrowsingView();
        MovieView movieView = new MovieView();
        TheaterView theaterView = new TheaterView();
        ShowView showView = new ShowView();
        BookingView bookingView = new BookingView();


        // controllers
        UserController userController = new UserController(userService, userView);
        BookingController bookingController = new BookingController(bookingService, userService, bookingView);
        ShowController showController = new ShowController(showService, bookingService, bookingController,showView);
        TheaterController theaterController = new TheaterController(theaterService, showController, theaterView);
        MovieController movieController = new MovieController(movieService, theaterController, movieView);
        BrowsingController browsingController = new BrowsingController(movieController, userController, theaterController, bookingController, browsingView);

        while (true) {
            try {
                User user = userController.authentication();
                if(user != null) {
                    Session.getInstance().setCurrentUser(user);
                    browsingController.userMenu();
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
                return;
            }
        }

    }
}
