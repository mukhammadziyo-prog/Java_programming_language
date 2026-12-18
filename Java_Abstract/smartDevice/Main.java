package Java_Abstract.smartDevice;

import java.util.ArrayList;
import java.util.List;

public class Main{
    public static void main(String[] args){
        List<SmartDevice> devices = new ArrayList<>();

        devices.add(new SmartLight("Mehmonxona chirogi" , true , 88));
        devices.add(new SmartAC("Yotoqxona konditsioneri" , true , 17));

        double totalPower = 0;

        for(SmartDevice device : devices){
            device.turnOn();
            device.operate();

            totalPower += device.getPowerConsumption();
            System.out.println("---");
        }
        System.out.println("Uydagi umumiy quvvat sarfi: " + totalPower + " vatt/soat");
    }
}


/*
public class Main {
    public static void main(String[] args) {
        // 2 ta elementli SmartDevice massivi
        SmartDevice[] devices = new SmartDevice[2];
        devices[0] = new SmartLight("Oshxona chirog'i", 100);
        devices[1] = new SmartAC("Zal konditsioneri", 20);

        double totalPower = 0;

        for (SmartDevice device : devices) {
            device.turnOn();
            device.operate();
            totalPower += device.getPowerConsumption();
        }

        System.out.println("Umumiy quvvat sarfi: " + totalPower + " Vatt/soat");
    }
}
 */