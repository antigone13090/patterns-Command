package headfirst.designpatterns.command;

public class CeilingFan {
    public static final int HIGH = 3, MEDIUM = 2, LOW = 1, OFF = 0;

    private final String location;
    private int speed = OFF;

    public CeilingFan(String location) { this.location = location; }

    public void high() { speed = HIGH; System.out.println(location + " ceiling fan is on high"); }
    public void medium() { speed = MEDIUM; System.out.println(location + " ceiling fan is on medium"); }
    public void low() { speed = LOW; System.out.println(location + " ceiling fan is on low"); }
    public void off() { speed = OFF; System.out.println(location + " ceiling fan is off"); }

    public int getSpeed() { return speed; }
}
