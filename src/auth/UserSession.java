package auth;

public class UserSession {
    private static UserSession instance;
    private String username;
    private boolean isAuthorized;

    private UserSession() {
        this.isAuthorized = false;
    }

    public static synchronized UserSession getInstance() {
        if (instance == null) {
            instance = new UserSession();
        }
        return instance;
    }

    public void logIn(String username) {
        this.username = username;
        this.isAuthorized = true;
        System.out.println("[AUTH]: Користувач " + username + " успішно увійшов в аккаунт.");
    }

    public String getUsername() { return username; }
    public boolean isAuthorized() { return isAuthorized; }
}