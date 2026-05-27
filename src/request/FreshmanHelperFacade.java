package request;

public class FreshmanHelperFacade {
    private String studentGroup;

    public FreshmanHelperFacade(String studentGroup) {
        this.studentGroup = studentGroup;
    }

    public void askForStudyHelp() {
        System.out.println("\n[FACADE] Ініціалізація академічного запиту...");
        RequestCreator creator = new AcademicCreator();
        creator.processRequest();
    }

    public void askForDormitoryHelp() {
        System.out.println("\n[FACADE] Ініціалізація запиту щодо гуртожитку...");
        RequestCreator creator = new DormitoryCreator();
        creator.processRequest();
    }

    public void showMySchedule() {
        System.out.println("\n[FACADE] Ініціалізація запиту розкладу...");
        SupportRequest scheduleRequest = new ScheduleAdapter(studentGroup);
        scheduleRequest.send();
    }
}