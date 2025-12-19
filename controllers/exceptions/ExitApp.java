package controllers.exceptions;

public class ExitApp extends RuntimeException {
    public ExitApp() {
        super("Thanks for using our application.");
    }
}
