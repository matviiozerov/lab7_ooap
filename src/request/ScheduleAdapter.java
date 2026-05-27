package request;

public class ScheduleAdapter implements SupportRequest {
    private LegacyUniversitySchedule legacySystem;
    private String groupCode;

    public ScheduleAdapter(String groupCode) {
        this.legacySystem = new LegacyUniversitySchedule();
        this.groupCode = groupCode;
    }

    @Override
    public void send() {
        System.out.println("[ADAPTER] Адаптація запиту на розклад для старої системи...");
        legacySystem.fetchTimetable(groupCode);
    }
}