package factory;

import model.*;


  public class UserFactory {
    public static User createUser(String role, String name, SwipeCard card) {
        switch (role.toLowerCase()) {
            case "student": return new Student(name, card);
            case "staff": return new Staff(name, card);
            case "security": return new Security(name, card);
            case "visitor": return new Visitor(name, card);
            case "cleaner": return new Cleaner(name, card);
            case "manager": return new Manager(name, card);
            case "emergency": return new EmergencyResponder(name, card);
            default: return null;
        }
    }
}
