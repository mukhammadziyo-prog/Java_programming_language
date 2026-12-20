package Java_Abstract.test;

abstract class Room implements getLight {
    protected String roomName;
    protected boolean light = false; // Dastlab chiroq o'chiq

    public Room(String roomName) {
        this.roomName = roomName;
    }

    @Override
    public boolean turnOnLight() {
        if (!light) {
            light = true;
            System.out.println(roomName + "'s light is turned ON.");
        } else {
            System.out.println(roomName + "'s light is ALREADY ON.");
        }
        return light;
    }

    @Override
    public boolean turnOffLight() {
        if (light) {
            light = false;
            System.out.println(roomName + "'s light is turned OFF.");
        } else {
            System.out.println(roomName + "'s light is ALREADY OFF.");
        }
        return light;
    }

    // Chiroqning joriy holatini tekshirish metodi
    public void isLightOn() {
        if (light) {
            System.out.println("Status: " + roomName + "'s light is ON");
        } else {
            System.out.println("Status: " + roomName + "'s light is OFF");
        }
    }

    @Override
    public void showRoomInfo() {
        System.out.println("Room: " + this.roomName);
        System.out.println("---------------------------");
    }

    abstract void enterHomeItems();
}

class LivingRoom extends Room {
    private final String livingRoomItem1;
    private final String livingRoomItem2;
    private final String livingRoomItem3;

    public LivingRoom(String roomName, String livingRoomItem1, String livingRoomItem2, String livingRoomItem3) {
        super(roomName);
        this.livingRoomItem1 = livingRoomItem1;
        this.livingRoomItem2 = livingRoomItem2;
        this.livingRoomItem3 = livingRoomItem3;
    }

    @Override
    public void enterHomeItems() {
        System.out.println("Home item 1: " + this.livingRoomItem1);
        System.out.println("Home item 2: " + this.livingRoomItem2);
        System.out.println("Home item 3: " + this.livingRoomItem3);
    }
}

class Kitchen extends Room {
    private final String kitchenItem1;
    private final String kitchenItem2;
    private final String kitchenItem3;

    public Kitchen(String roomName, String kitchenItem1, String kitchenItem2, String kitchenItem3) {
        super(roomName);
        this.kitchenItem1 = kitchenItem1;
        this.kitchenItem2 = kitchenItem2;
        this.kitchenItem3 = kitchenItem3;
    }

    @Override
    public void enterHomeItems() {
        System.out.println("Kitchen item 1: " + this.kitchenItem1);
        System.out.println("Kitchen item 2: " + this.kitchenItem2);
        System.out.println("Kitchen item 3: " + this.kitchenItem3);
    }
}

class Bedroom extends Room implements getLight{
    private final String bedroomItem1;
    private final String bedroomItem2;
    private final String bedroomItem3;
    private final String bedroomItem4;
    private final String bedroomItem5;

    public Bedroom(String roomName , String bedroomItem1 , String bedroomItem2 , String bedroomItem3 , String bedroomItem4 , String bedroomItem5){
        super(roomName);
        this.bedroomItem1 = bedroomItem1;
        this.bedroomItem2 = bedroomItem2;
        this.bedroomItem3 = bedroomItem3;
        this.bedroomItem4 = bedroomItem4;
        this.bedroomItem5 = bedroomItem5;
    }

    @Override
    public void showRoomInfo(){
        System.out.println("Room: " + this.roomName);
        System.out.println("---------------------------");
    }



    @Override
    public void enterHomeItems(){
        System.out.println("Home item 1: " + this.bedroomItem1);
        System.out.println("Home item 2: " + this.bedroomItem2);
        System.out.println("Home item 3: " + this.bedroomItem3);
        System.out.println("Home item 4: " + this.bedroomItem4);
        System.out.println("Home item 5: " + this.bedroomItem5);
    }




}

public class Main {
    public static void main(String[] args) {
        LivingRoom livingRoom = new LivingRoom("Living Room", "Sofa", "Television", "Piano");
        livingRoom.showRoomInfo();
        livingRoom.enterHomeItems();
        livingRoom.isLightOn();      // OFF
        livingRoom.turnOnLight();    // Yoqamiz -> true qaytaradi
        livingRoom.turnOnLight();    // Yana bossak -> ALREADY ON deydi
        livingRoom.isLightOn();      // ON

        System.out.println();

        Kitchen kitchen = new Kitchen("Kitchen", "Fridge", "Microwave", "Table");
        kitchen.showRoomInfo();
        kitchen.enterHomeItems();
        kitchen.turnOnLight();       // Yoqamiz
        kitchen.turnOffLight();      // O'chiramiz -> false qaytaradi
        kitchen.isLightOn();    // OFF

        Bedroom bedroom = new Bedroom("Bedroom", "Bed" , "Mattress" , "Desk" , "Wardrobe","Bookshelf");
        bedroom.showRoomInfo();
        bedroom.enterHomeItems();
        bedroom.turnOnLight();
        bedroom.turnOffLight();
        bedroom.isLightOn();
    }
}
