package headfirst.designpatterns.command;

public class RemoteLoader {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();

        Light livingRoomLight = new Light("Living Room");
        Light kitchenLight = new Light("Kitchen");
        CeilingFan fan = new CeilingFan("Living Room");
        GarageDoor garageDoor = new GarageDoor("Main House");
        Stereo stereo = new Stereo("Living Room");

        // Commands
        Command livingRoomLightOn = new LightOnCommand(livingRoomLight);
        Command livingRoomLightOff = new LightOffCommand(livingRoomLight);
        Command kitchenLightOn = new LightOnCommand(kitchenLight);
        Command kitchenLightOff = new LightOffCommand(kitchenLight);

        Command fanHigh = new CeilingFanHighCommand(fan);
        Command fanMedium = new CeilingFanMediumCommand(fan);
        Command fanOff = new CeilingFanOffCommand(fan);

        Command garageUp = new GarageDoorUpCommand(garageDoor);
        Command garageDown = new GarageDoorDownCommand(garageDoor);

        Command stereoOn = new StereoOnWithCDCommand(stereo);
        Command stereoOff = new StereoOffCommand(stereo);

        // Slots
        remote.setCommand(0, livingRoomLightOn, livingRoomLightOff);
        remote.setCommand(1, kitchenLightOn, kitchenLightOff);
        remote.setCommand(2, fanHigh, fanOff);
        remote.setCommand(3, garageUp, garageDown);
        remote.setCommand(4, stereoOn, stereoOff);

        // Macro: party
        Command[] partyOn = { livingRoomLightOn, kitchenLightOn, stereoOn, fanMedium };
        Command[] partyOff = { livingRoomLightOff, kitchenLightOff, stereoOff, fanOff };
        remote.setCommand(5, new MacroCommand(partyOn), new MacroCommand(partyOff));

        System.out.println(remote);

        remote.onButtonWasPushed(0);
        remote.offButtonWasPushed(0);
        remote.undoButtonWasPushed();

        remote.onButtonWasPushed(2);
        remote.undoButtonWasPushed();

        System.out.println("\n--- Party macro ---");
        remote.onButtonWasPushed(5);
        remote.undoButtonWasPushed();
        remote.offButtonWasPushed(5);
    }
}
