
package PlantsNursery;

public class PurchaseOrder {

    String name;
    String Phone;
    int age;
    String Email;
    private Plant plant;
    private boolean Gift;
    private boolean Pot;
    private boolean Kettle;

    public PurchaseOrder(String name, String Phone, int age, String Email, boolean Gift, Plant p) {
        this.name = name;
        this.Phone = Phone;
        this.age = age;
        this.Email = Email;
        
       
        this.Gift = Gift;
        this.plant = p;
    }

    public PurchaseOrder(String name, String Phone, int age, String Email, Plant plant, boolean Gift, boolean Pot, boolean Kettle) {
        this.name = name;
        this.Phone = Phone;
        this.age = age;
        this.Email = Email;
        this.plant = plant;
        this.Gift = Gift;
        this.Pot = Pot;
        this.Kettle = Kettle;
    }
    
    

    public PurchaseOrder(String name, String Phone, int age, String Email) {
        this.name = name;
        this.Phone = Phone;
        this.age = age;
        this.Email = Email;
    }

   
    public boolean getGift() {
        return Gift;
    }

    public void setGift(boolean Gift) {
        this.Gift = Gift;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return Phone;
    }

    public void setPhone(String Phone) {
        this.Phone = Phone;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String Email) {
        this.Email = Email;
    }

    public Plant getPlant() {
        return plant;
    }

    public void setPlant(Plant plant) {
        this.plant = plant;
    }

    public boolean isPot() {
        return Pot;
    }

    public void setPot(boolean Pot) {
        this.Pot = Pot;
    }

    public boolean isKettle() {
        return Kettle;
    }

    public void setKettle(boolean Kettle) {
        this.Kettle = Kettle;
    }

   
    
    public String toString(){
        return name + " - " + plant.getName();
    }
    
    
}
