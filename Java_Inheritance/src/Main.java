package Java_Inheritance.src;

public class Main{
    public static void main(String[] args){
        SmartLight smartLight = new SmartLight("Mehmonxona chirogi" , 101);
        SmartThermostat smartThermostat = new SmartThermostat("Yotoqxona termostati" , 22.5);

        smartLight.turnOn();
        smartThermostat.turnOn();
        smartThermostat.setTemperature(24);
        smartLight.status();
        smartThermostat.status();
        smartLight.turnOff();
        smartThermostat.turnOff();
    }
}
