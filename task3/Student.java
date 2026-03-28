package task3;

public class Student {
    private final String name;
    private final String groupName;

    public Student(String name, String groupName) {
        this.name = name;
        this.groupName = groupName;
    }

    public String getName()      { return name; }
    public String getGroupName() { return groupName; }

    @Override
    public String toString() {
        return name + " (" + groupName + ")";
    }
}
