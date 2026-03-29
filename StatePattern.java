package DesignPattern;

interface  DoorState {
    void open();
}

class LockState implements DoorState {
    @Override
    public void open() {
        System.out.println("Door lock and can't open");
    }
}

class UnlockState implements DoorState {
    @Override
    public void open() {
        System.out.println("Door open");
    }
}

class Door{
    DoorState doorState;
   void setDoorState(DoorState doorState){
       this.doorState=doorState;
   }
    void openDoor(){
       doorState.open();
    }
}

public class StatePattern {
    public static void main(String[] args) {
        Door  door = new Door();
        door.setDoorState(new LockState());
        door.openDoor();
        door.setDoorState(new UnlockState());
        door.openDoor();
    }
}
