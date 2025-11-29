import java.util.ArrayList;

public class Group {
    protected String name;
    protected String description;
    protected ArrayList<User> members = new ArrayList<>();

    public Group(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public boolean isMember(User u) {
        return members.contains(u);
    }

    public void addMember(User u) {
        if (!members.contains(u)) {
            members.add(u);
            u.addGroup(this);
            System.out.println(u.getName() + " has been successfully enrolled in group " + name);
        }
    }

    public void printMembers() {
        System.out.println("*******************************");
        System.out.println("Members of group " + name);
        System.out.println("*******************************");

        int i = 1;
        for (User u : members) {
            System.out.println(i + ": " + u.getName());
            i++;
        }
        System.out.println("-----------------------------");
    }

    public String getName() {
        return name;
    }
}
