package profile;
import auth.UserSession; // Імпортуємо твою сесію

public class ProfileProxy implements Profile {
    private Profile realProfile;

    public ProfileProxy(Profile realProfile) {
        this.realProfile = realProfile;
    }

    @Override
    public void showProfile() {
        if (UserSession.getInstance().isAuthorized()) {
            realProfile.showProfile();
        } else {
            System.out.println("[PROXY] Доступ заборонено! Ви не авторизовані в системі адаптації.");
        }
    }
}