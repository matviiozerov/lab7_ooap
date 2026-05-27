import auth.UserSession;
import profile.*;
import request.FreshmanHelperFacade;

public class Main {
    public static void main(String[] args) {
        // 1. Авторизація (Singleton)
        UserSession session = UserSession.getInstance();
        session.logIn("Матвій Озеров");

        if (session.isAuthorized()) {
            System.out.println("\n--- 1 ГРУПА ПАТЕРНІВ: DECORATOR + PROXY ---");

            // Створюємо реальний профіль (Builder)
            Profile realProfile = new ProfileBuilder(session.getUsername(), "КН-11")
                    .setTelegram("@lak3mo")
                    .addTag("Програмування")
                    .build();

            // Обгортаємо в Proxy (для перевірки доступу)
            Profile proxyProfile = new ProfileProxy(realProfile);

            // Обгортаємо в Decorator (додаємо статус старости)
            Profile starostaProfile = new RoleDecorator(proxyProfile, "Староста групи КН-11");

            // Викликаємо показ. Спочатку спрацює Декоратор, потім Proxy перевірить права, і тоді виведеться профіль
            starostaProfile.showProfile();


            System.out.println("\n--- 2 ГРУПА ПАТЕРНІВ: ADAPTER + FACADE ---");

            // Створюємо Фасад для нашого першокурсника
            FreshmanHelperFacade helper = new FreshmanHelperFacade("КН-11");

            // Першокурсник просто тисне на "кнопки", а Фасад під капотом розбирається з Фабриками та Адаптерами
            helper.showMySchedule(); // Викличе Adapter
            helper.askForStudyHelp(); // Викличе Factory Method
        }
    }
}