import java.util.ArrayList;

public class User {

	
    String name;
    String email;
    private ArrayList<User> friends = new ArrayList<>();
    private ArrayList<Group> groups = new ArrayList<>();
    
    public User(String name, String email) {
    	System.out.println("User " + name + " with Email:"+ email );
        if (!email.matches("(ics|iis|dai)[0-9]{3,5}@uom.edu.gr")) {
        	
        	System.out.println("User " + name + " has not been created. Email format is not acceptable.");
            return;
        }

        this.name = name;
        this.email = email;
    }
    
    public String getName() {
        return name;
    }
    
    public ArrayList<User> getFriends() {
        return friends;
    }
    
     public boolean isFriend(User other) {
        return friends.contains(other);
     }
     
         public void addFriend(User other) {
        if (other == this) return;

        if (!isFriend(other)) {
            friends.add(other);
            other.friends.add(this);
            System.out.println(this.name + " and " + other.name + " are now friends!");
        }
    }
         
         public ArrayList<User> commonFriends(User other) {
        	 ArrayList<User> common = new ArrayList<>();
             
        	 for (User f : friends) {
                 if (other.friends.contains(f)) {
                     common.add(f);
                 }
             }
             return common;
         }
         
         public void printCommonFriends(User other) {
        	 System.out.println("************************");   
        	 System.out.println("Common friends of " + this.name + " and " + other.name);
        	    System.out.println("**************************************");

        	    int i = 1;
        	    for (User f : friends) {
        	        if (other.friends.contains(f)) {
        	            System.out.println(i + ": " + f.name);
        	            i++;
        	        }
        }
        System.out.println("--------------------------------------");
       
        	 
         }
         
         public void printFriends() {
        	    System.out.println("************************");
        	    System.out.println("Friends of " + this.name);
        	    System.out.println("************************");

        	    int i = 1;
        	    for (User f : friends) {
        	        System.out.println(i + ": " + f.name);
        	        i++;
        	    }
             System.out.println("-----------------------");
         }
         
         public void addGroup(Group g) {
        	    groups.add(g);
        	}

        	public void printGroups() {
        	    System.out.println("**************************************");
        	    System.out.println("Groups that " + name + " has been enrolled in");
        	    System.out.println("**************************************");

        	    int i = 1;
        	    for (Group g : groups) {
        	        System.out.println(i + ": " + g.getName());
        	        i++;
        	    }
        	    System.out.println("--------------------------------------");
        	}
        	
        	public void printInfectionNetwork() {
        	    System.out.println("*******************************");
        	    System.out.println(name + " has been infected. The following users have to be tested");
        	    System.out.println("*******************************");

        	    ArrayList<User> tested = new ArrayList<>();

        	   
        	    
        	    for (User f : friends) {
        	        if (!tested.contains(f)) {
        	            tested.add(f);
        	        }

        	        for (User ff : f.getFriends()) {
        	            if (!tested.contains(ff) && ff != this) {
        	                tested.add(ff);
        	            }
        	        }
        	    }

        	    for (User u : tested) {
        	        System.out.println(u.getName());
        	    }
        	    System.out.println("-----------------------------");
        	}
         
     
}


 

