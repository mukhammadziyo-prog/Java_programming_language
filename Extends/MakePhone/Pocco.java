package Extends.MakePhone;

import Extends.Device;

public class Pocco extends MakeDevice{
    public Pocco(String model , int capacity , double price , boolean isWorking , boolean isNew){
        super(model , capacity , price , isWorking , isNew);
    }

    public String getModel(){
        return model;
    }
    public void setModel(String newModel){
        this.model = newModel;
    }

}