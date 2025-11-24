package TaskManager;

public class TeamMember {
    private static int nextId = 1;  // static ID generator

    private final int id;
    private String name;
    private String email;

    public TeamMember(String name, String email) {
        this.id = nextId;
        nextId++;

        validateString("name", name);
        this.name = name;

        validateString("email", email);
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        validateString("name", name);
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        validateString("email", email);
        this.email = email;
    }

    private void validateString(String field, String input) {
        if(input == null || input.isEmpty()) {
            throw new IllegalArgumentException(field + " is null or empty");
        }
    }
}
