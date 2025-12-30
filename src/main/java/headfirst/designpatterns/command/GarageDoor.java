package headfirst.designpatterns.command;

public class GarageDoor {
    private final String location;
    public GarageDoor(String location) { this.location = location; }
    public void up() { System.out.println(location + " garage door is up"); }
    public void down() { System.out.println(location + " garage door is down"); }
}
