/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PlantsNursery;

public class Plant {
    String name;
    String nursery;
    private boolean Indoor;
    String picName;
    String type;

    public Plant(String name, String nursery, boolean Indoor, String picName) {
        this.name = name;
        this.nursery = nursery;
        this.Indoor = Indoor;
        this.picName = picName;
    }

    public Plant(String name, boolean Indoor) {
        this.name = name;
        this.Indoor = Indoor;
    }

   

    public Plant(String name, String nursery) {
        this.name = name;
        this.nursery = nursery;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNursery() {
        return nursery;
    }

    public void setNursery(String nursery) {
        this.nursery = nursery;
    }

    public String getPicName() {
        return picName;
    }

    public void setPicName(String picName) {
        this.picName = picName;
    }
    
     public boolean isIndoor() {
        return Indoor;
    }

    public void setIndoor(boolean Indoor) {
        this.Indoor = Indoor;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    
}
