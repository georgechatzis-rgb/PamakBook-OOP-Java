
public class ClosedGroup extends Group{

	public ClosedGroup(String name, String description) {
        super(name, description);
    }

    @Override
    public void addMember(User u) {

        if (members.isEmpty()) {
            members.add(u);
            u.addGroup(this);
            System.out.println(u.getName() + " has been successfully enrolled in group " + name);
            return;
        }

        for (User member : members) {
            if (member.isFriend(u)) {
                members.add(u);
                u.addGroup(this);
                System.out.println(u.getName() + " has been successfully enrolled in group " + name);
                return;
            }
        }

        System.out.println("FAILED: " + u.getName() + " cannot be enrolled in group " + name);
    }
}
