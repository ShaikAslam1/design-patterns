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
        SimpleRemoteControl remoteControl = new SimpleRemoteControl();
        /*
        Now we create a Light
        object. This will be the
        Receiver of the request.
         */
        Light light = new Light("Living Room");
        /*
        Here, create a command and
        pass the Receiver to it.
         */
        LightOnCommand lightOnCommand = new LightOnCommand(light);

        /*
        Here, pass the command
        to the invoker
         */
        remoteControl.sendCommand(lightOnCommand);
        /*
        And then we simulate the
        button being pressed.
         */
        remoteControl.buttonWasPressed();

        GarageDoor garageDoor = new GarageDoor("Garage");
        GarageDoorOpenCommand garageDoorOpenCommand = new GarageDoorOpenCommand(garageDoor);

        remoteControl.sendCommand(garageDoorOpenCommand);
        remoteControl.buttonWasPressed();
    }
}
