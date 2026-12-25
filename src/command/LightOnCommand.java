package command;

/*
This (Command interface) is a command, so we need to
implement the Command interface.
 */
public class LightOnCommand implements Command {

    Light light;

    /*
    The constructor is passed the specific
    light that this command is going to
    control—say the living room light—
    and stashes it in the light instance
    variable. When execute gets called,
    this is the light object that is going
    to be the receiver of the request.
     */
    public LightOnCommand(Light light) {
        this.light = light;
    }

    /*
    The execute() method calls
    the on() method on the
    receiving object, which is
    the light we are controlling.
     */
    @Override
    public void execute() {
        light.on();
    }

    @Override
    public void undo() {
        light.off();
    }
}
