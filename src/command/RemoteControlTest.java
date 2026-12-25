package command;

// This is our Client in Command Pattern-speak.
public class RemoteControlTest {
    public static void main(String[] args) {
        /*
        The remote is our Invoker;
        it will be passed a command
        object that can be used to
        make requests.
         */
        SimpleRemoteControl simpleRemoteControl = new SimpleRemoteControl();
        /*
        Now we create a Light
        object. This will be the
        Receiver of the request.
         */
        Light livingRoomLight = new Light("Living Room");
        /*
        Here, create a command and
        pass the Receiver to it.
         */
        LightOnCommand lightOnCommand = new LightOnCommand(livingRoomLight);

        /*
        Here, pass the command
        to the invoker
         */
        simpleRemoteControl.sendCommand(lightOnCommand);
        /*
        And then we simulate the
        button being pressed.
         */
        simpleRemoteControl.buttonWasPressed();

        GarageDoor garageDoor = new GarageDoor("Garage");
        GarageDoorOpenCommand garageDoorOpenCommand = new GarageDoorOpenCommand(garageDoor);

        simpleRemoteControl.sendCommand(garageDoorOpenCommand);
        simpleRemoteControl.buttonWasPressed();

        RemoteControl remoteControl = new RemoteControl();
        LightOnCommand livingRoomLightOn =
                new LightOnCommand(livingRoomLight);
        LightOffCommand livingRoomLightOff =
                new LightOffCommand(livingRoomLight);
        remoteControl.setCommand(0, livingRoomLightOn, livingRoomLightOff);

        remoteControl.onButtonWasPushed(0);
        remoteControl.offButtonWasPushed(0);
        System.out.println(remoteControl);
        remoteControl.undoButtonWasPushed();
        remoteControl.offButtonWasPushed(0);
        remoteControl.onButtonWasPushed(0);
        System.out.println(remoteControl);
        remoteControl.undoButtonWasPushed();
    }
}
