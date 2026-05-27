package request;

public class LegacyUniversitySchedule {
    public void fetchTimetable(String groupCode) {
        System.out.println("[LEGACY SYSTEM] Підключення до старої бази БД_Універ_2005...");
        System.out.println("[LEGACY SYSTEM] Вивантаження розкладу для групи " + groupCode + ":");
        System.out.println(" - Понеділок: 1. Вища математика, 2. ООП");
        System.out.println(" - Вівторок: 1. Бази даних, 2. ООІ");
    }
}