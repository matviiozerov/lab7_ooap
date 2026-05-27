package profile;

import java.util.ArrayList;
import java.util.List;

class StudentProfile implements Profile {
    private final String name;
    private final String group;
    private final String bio;
    private final String photo;
    private final String telegram;
    private final List<String> tags;

    public StudentProfile(ProfileBuilder builder) {
        this.name = builder.name;
        this.group = builder.group;
        this.bio = builder.bio;
        this.photo = builder.photo;
        this.telegram = builder.telegram;
        this.tags = builder.tags;
    }

    @Override
    public void showProfile() {
        System.out.println("=== ПРОФІЛЬ ПЕРШОКУРСНИКА ===");
        System.out.println("Ім'я: " + name + " | Група: " + group);
        System.out.println("Фото профілю: " + photo);
        System.out.println("Про себе: " + bio);
        System.out.println("Telegram: " + (telegram != null ? telegram : "[Не підключено]"));
        System.out.println("Теги інтересів: " + (tags.isEmpty() ? "[Немає тегів]" : tags));
    }
}