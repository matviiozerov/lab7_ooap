package profile;

public abstract class ProfileDecorator implements Profile {
    protected Profile wrapper;

    public ProfileDecorator(Profile wrapper) {
        this.wrapper = wrapper;
    }

    @Override
    public void showProfile() {
        wrapper.showProfile();
    }
}