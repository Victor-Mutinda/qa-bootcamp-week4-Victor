package io.tana.bootcamp.validator;

/**
 * A user profile. The settings can be missing (null).
 */
public class User {
// final is used to ensure the variable reference can't be changed once initialized.
    private final String name; // Instance variable - lifespan is tied to each object created.
    private final Settings settings;

    public User(String name, Settings settings) {
        this.name = name;
        this.settings = settings;
    }

    public String getName() {
        return name;
    }

    public Settings getSettings() {
        return settings;
    }
}
