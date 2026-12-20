import java.util.*;

interface ICommand{
    void execute();
    void undo();
}

interface Appliance{
    void SwitchOn();
    void SwitchOff();
}

class RemoteControl{

    private static final int buttons = 4;
    private List<ICommand> commands;
    private List<Boolean> isPressed;

    public RemoteControl(){

        commands = new ArrayList<>();
        isPressed = new ArrayList<>();
        for(int i=0; i<buttons; i++){
            commands.add(i, null);
            isPressed.add(i, false);
        }
    }

    public void setCommand(int ind, ICommand command){
        if(ind<0 || ind>=buttons || commands.get(ind) !=null){
            System.out.println("Incorrect index or the index is already occupied");
            return;
        }
        commands.set(ind, command);
    }

    public void pressButton(int ind){
        if(ind<0 || ind>=buttons){
            System.out.println("Incorrect index");
            return;
        }
        if(commands.get(ind) == null){
            System.out.println("Button not assigned");
            return;
        }
        ICommand command = commands.get(ind);
        if(isPressed.get(ind) == false){
            command.execute();
            isPressed.set(ind, true);
        }
        else{
            command.undo();
            isPressed.set(ind, false);
        }
    }
}

class Fan implements Appliance{

    @Override
    public void SwitchOn() {
        System.out.println("Fan is switched on");
    }

    @Override
    public void SwitchOff() {
        System.out.println("Fan is switched off");
    }
}

class Light implements Appliance{

    @Override
    public void SwitchOn() {
        System.out.println("Light is switched on");
    }

    @Override
    public void SwitchOff() {
        System.out.println("Light is switched off");
    }
}

class FanCommand implements ICommand{

    private Appliance fan;

    FanCommand(Appliance fan){
        this.fan = fan;
    }
    @Override
    public void execute() {
        fan.SwitchOn();
    }

    @Override
    public void undo() {
        fan.SwitchOff();
    }
}

class LightCommand implements ICommand{

    private Appliance light;

    LightCommand(Appliance light){
        this.light = light;
    }
    @Override
    public void execute() {
        light.SwitchOn();
    }

    @Override
    public void undo() {
        light.SwitchOff();
    }
}

class CommandDesignRemote{
    public static void main(String[] args){

        RemoteControl remoteControl = new RemoteControl();
        ICommand fanCommand = new FanCommand(new Fan());
        ICommand lightCommand = new LightCommand(new Light());
        remoteControl.setCommand(0,fanCommand);
        remoteControl.setCommand(3,lightCommand);

        remoteControl.pressButton(0);
        remoteControl.pressButton(0);
        remoteControl.pressButton(3);
        remoteControl.pressButton(3);
        remoteControl.pressButton(4);
        remoteControl.pressButton(2);
    }
}