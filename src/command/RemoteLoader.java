package command;

public class RemoteLoader {

    public static void main(String[] args) {
        RemoteControl remoteControl = new RemoteControl();
        Light livingRoomLight = new Light("Living Room");
        Light kitchenLight = new Light("Kitchen");
        CeilingFan ceilingFan = new CeilingFan("Living Room");
        GarageDoor garageDoor = new GarageDoor("Garage");
        Stereo stereo = new Stereo("Living Room");
        LightOnCommand livingRoomLightOn =
                new LightOnCommand(livingRoomLight);
        LightOffCommand livingRoomLightOff =
                new LightOffCommand(livingRoomLight);
        LightOnCommand kitchenLightOn =
                new LightOnCommand(kitchenLight);
        LightOffCommand kitchenLightOff =
                new LightOffCommand(kitchenLight);
        CeilingFanOnCommand ceilingFanOn =
                new CeilingFanOnCommand(ceilingFan);
        CeilingFanOffCommand ceilingFanOff =
                new CeilingFanOffCommand(ceilingFan);
        GarageDoorUpCommand garageDoorUp =
                new GarageDoorUpCommand(garageDoor);
        GarageDoorDownCommand garageDoorDown =
                new GarageDoorDownCommand(garageDoor);
        StereoOnWithCDCommand stereoOnWithCD =
                new StereoOnWithCDCommand(stereo);
        StereoOffCommand stereoOff =
                new StereoOffCommand(stereo);

        remoteControl.setCommand(0, livingRoomLightOn, livingRoomLightOff);
        remoteControl.setCommand(1, kitchenLightOn, kitchenLightOff);
        remoteControl.setCommand(2, ceilingFanOn, ceilingFanOff);
        remoteControl.setCommand(3, stereoOnWithCD, stereoOff);
        /*
        You can use Java’s lambda expressions to skip the step
        of creating all those concrete command objects.
        remoteControl.setCommand(0,() -> livingRoomLight.on(),
                                 () -> livingRoomLight.off());
         */

        System.out.println(remoteControl);

        remoteControl.onButtonWasPushed(0);
        remoteControl.offButtonWasPushed(0);
        remoteControl.onButtonWasPushed(1);
        remoteControl.offButtonWasPushed(1);
        remoteControl.onButtonWasPushed(2);
        remoteControl.offButtonWasPushed(2);
        remoteControl.onButtonWasPushed(3);
        remoteControl.offButtonWasPushed(3);

        // Ceiling fan High, Medium, Low
        System.out.println("CeilingFan High, Medium, Low Testing...");
        CeilingFanMediumCommand ceilingFanMedium =
                new CeilingFanMediumCommand(ceilingFan);
        CeilingFanHighCommand ceilingFanHigh =
                new CeilingFanHighCommand(ceilingFan);
        CeilingFanOffCommand ceilingFanOff2 =
                new CeilingFanOffCommand(ceilingFan);
        remoteControl.setCommand(0, ceilingFanMedium, ceilingFanOff2);
        remoteControl.setCommand(1, ceilingFanHigh, ceilingFanOff2);
        remoteControl.onButtonWasPushed(0);
        remoteControl.offButtonWasPushed(0);
        System.out.println(remoteControl);
        remoteControl.undoButtonWasPushed();
        remoteControl.onButtonWasPushed(1);
        System.out.println(remoteControl);
        remoteControl.undoButtonWasPushed();

        Light mLight = new Light("Living Room");
        TV mTV = new TV("Living Room");
        Stereo mStereo = new Stereo("Living Room");
        Hottub mHottub = new Hottub();

        LightOnCommand mLightOnCommand =
                new LightOnCommand(mLight);
        StereoOnCommand mStereoOnCommand =
                new StereoOnCommand(mStereo);
        TvOnCommand mTvOnCommand =
                new TvOnCommand(mTV);
        HottubOnCommand mHottubOnCommand =
                new HottubOnCommand(mHottub);

        LightOffCommand mLightOffCommand =
                new LightOffCommand(mLight);
        StereoOffCommand mStereoOffCommand =
                new StereoOffCommand(mStereo);
        TvOffCommand mTvOffCommand =
                new TvOffCommand(mTV);
        HottubOffCommand mHottubOffCommand =
                new HottubOffCommand(mHottub);

        Command[] partyOn = {mLightOnCommand, mStereoOnCommand, mTvOnCommand, mHottubOnCommand};
        Command[] partyOff = {mLightOffCommand, mStereoOffCommand, mTvOffCommand, mHottubOffCommand};

        MacroCommand partyOnMacro =  new MacroCommand(partyOn);
        MacroCommand partyOffMacro = new MacroCommand(partyOff);

        remoteControl.setCommand(0, partyOnMacro, partyOffMacro);

        System.out.println("Party Commands start");

        System.out.println(remoteControl);
        System.out.println("--- Pushing Macro On---");
        remoteControl.onButtonWasPushed(0);
        System.out.println("--- Pushing Macro Off---");
        remoteControl.offButtonWasPushed(0);
    }
}
