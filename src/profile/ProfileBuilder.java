package profile;

import java.util.ArrayList;
import java.util.List;

public class ProfileBuilder {
    public String name;
    public String group;

    public String bio = "[Опис відсутній]";
    public String photo = "default_avatar.png"; // Умовне дефолтне фото
    public String telegram = null;
    public List<String> tags = new ArrayList<>();

    public ProfileBuilder(String name, String group) {
        this.name = name;
        this.group = group;
    }

    public ProfileBuilder setBio(String bio) {
        this.bio = bio;
        return this;
    }

    public ProfileBuilder setPhoto(String photoFileName) {
        this.photo = photoFileName;
        return this;
    }

    public ProfileBuilder setTelegram(String telegram) {
        this.telegram = telegram;
        return this;
    }

    public ProfileBuilder addTag(String tag) {
        this.tags.add(tag);
        return this;
    }

    public StudentProfile build() {
        if (group == null || group.equals("НЕІСНУЮЧА_ГРУПА")) {
            throw new DataIntegrityException("Помилка цілісності даних: вказаної групи не існує в системі університету!");
        }
        return new StudentProfile(this);
    }
}