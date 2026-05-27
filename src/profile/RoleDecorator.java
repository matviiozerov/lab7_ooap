package profile;

public class RoleDecorator extends ProfileDecorator {
    private String role;

    public RoleDecorator(Profile wrapper, String role) {
        super(wrapper);
        this.role = role;
    }

    @Override
    public void showProfile() {
        super.showProfile();
        System.out.println("!!! ️СПЕЦІАЛЬНИЙ СТАТУС: [" + role + "] !!!");
    }
}