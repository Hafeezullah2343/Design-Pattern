package DesignPattern;

interface Command {
    void execute();
}

class TV{
    void turnOn(){
        System.out.println("TV turned on");
    }
    void turnOff(){
        System.out.println("TV turned off");
    }
}

class TurnOnTv implements Command{
    TV tv;
    TurnOnTv(TV tv){
        this.tv = tv;
    }
    @Override
    public void execute() {
        tv.turnOn();
    }
}

class TurnOffTv implements Command{
    TV tv;
    TurnOffTv(TV tv){
        this.tv = tv;
    }
    @Override
    public void execute() {
        tv.turnOff();
    }
}

class RemoteControl{
    Command command;
    void setCommand(Command command){
        this.command = command;
    }

    void pressButton(){
        command.execute();
    }
}

public class CommandPattern {

    public static void main(String[] args) {

        RemoteControl remoteControl = new RemoteControl();
        TV tv = new TV();

        Command on = new TurnOnTv(tv);
        Command off = new TurnOffTv(tv);

        remoteControl.setCommand(on);
        remoteControl.pressButton();

        remoteControl.setCommand(off);
        remoteControl.pressButton();
    }
}