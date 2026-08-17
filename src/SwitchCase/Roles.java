package SwitchCase;

public enum Roles
{
    NormalUser(0,"A Standard user with standrad access level"),
    SoftwareDeveloper(1, "Software Developer"),
    ItServiceUser(2, "User which has partial admin access levels for helping employees."),
    Admin(3, "Main admin whos has the highest access level.");

    private final int id;
    private String description;

    Roles(int id, String description){
        this.id = id;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }
}
