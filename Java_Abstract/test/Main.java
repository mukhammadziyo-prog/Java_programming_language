package Java_Abstract.test;

abstract class Room{
    protected String roomName;

    public Room(String roomName){
        this.roomName = roomName;
    }

    abstract void enterHomeItems();


}

class LivingRoom extends Room implements getLight{

    private String livingRoonItem1;
    private String livingRoonItem2;
    private String livingRoonItem3;

    private boolean light;
    public LivingRoom(String roomName , String livingRoonItem1 , String livingRoonItem2 , String livingRoonItem3){
        super(roomName);
        this.livingRoonItem1 = livingRoonItem1;
        this.livingRoonItem2 = livingRoonItem2;
        this.livingRoonItem3 = livingRoonItem3;
    }

    @Override
    public boolean turnOnLight(){
        return light = true;
    }

    @Override
    public boolean turnOffLight(){
        return light = false;
    }

    public String isLightOn(){
        if(light){
            return roomName+ "'s light is ONN";
        } else {
            return roomName+ "'s light is OFF";
        }
    }


    @Override
    public void showRoomInfo(){
        System.out.println("Room: " + this.roomName);
    }
    @Override
    public void enterHomeItems(){
        System.out.println("Home item 1: " + this.livingRoonItem1);
        System.out.println("Home item 2: " + this.livingRoonItem2);
        System.out.println("Home item 3: " + this.livingRoonItem3);
    }
}


public class Main {
    public static void main(String[] args){

    }
}



