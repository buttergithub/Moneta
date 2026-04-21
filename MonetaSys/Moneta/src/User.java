public class User {
    private String name;

    public User(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("User name cannot be empty.");
        }

        if (name.trim().length() < 2) {
            throw new InvalidNameException("User name must have at least 2 characters.");
        }

        this.name = name.trim();
    }

    public String getName() {
        return name;
    }
}