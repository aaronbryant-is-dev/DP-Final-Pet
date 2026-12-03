public class PetModel {
    //add: thirst system
    //sleep state
    //clothing system -
    //mood system -
    private String petName ;
    private int hunger;
    private int thirst;
    private int happiness;
    private int energy;
    private boolean sleep;
    private boolean hasPet;
    private boolean hat;
    private boolean shirt;
    private boolean glasses;

    public PetModel() {
        this.petName = "";
        this.hunger = 10;
        this.thirst = 10;
        this.happiness = 10;
        this.energy = 10;
        this.sleep = false;
        this.hasPet = false;
        this.hat = false;
        this.glasses =false;
        this.shirt = false;
    }
    //clothes system
    public void hatOn(){
        if(hat){
            System.out.println("Is wearing a hat. " );
        }
        System.out.println("No hat.");
    }
    public void shirtOn(){
        if (shirt){
            System.out.println("Is wearing a shirt.");
        }
        System.out.println("No shirt.");
    }
    public void glassesOn(){
        if(glasses){
            System.out.println(" Is wearing sunglasses.");
        }
        System.out.println("No sunglasses.");
    }

    public boolean hasPet(){
        return hasPet;
    }
    //sleep system
    public boolean isSleep(){
        return sleep;
    }
    public void goSleep(){
        sleep = true;
    }
    public void wake(){
        hunger = 10;
        thirst = 10;
        happiness = 10;
        energy = 10;
        sleep = false;
    }
    public String getName(){
        System.out.println("======================");
        return "Status of: " + petName;}
    public String getHunger(){ return "Hunger: " + hunger;}
    public String getThirst(){ return "Thirst: " + thirst;}
    public String getHappiness(){ return "Happiness: " + happiness;}
    public String getEnergy(){ return "Energy: " + energy;}


    public void feed(){
        if (sleep){
            System.out.println("Can't do that while sleeping.");
        }else {
            hunger -= 2;//hunger go down
            if (hunger < 0) hunger = 0;
            happiness += 2;//happiness go up
            if (happiness > 20) happiness = 20;
            System.out.println("You fed " + petName + ".");
        }
    }

    public void giveWater(){
        if (sleep){
            System.out.println("Can't do that while sleeping.");
        }else {
            thirst -= 2;//thirst go down
            if (thirst < 0) thirst = 0;
            happiness += 2;//happiness go up
            if (happiness > 20) happiness = 20;
            System.out.println("You gave water to " + petName + ".");
        }
    }

    public void play(){
        if (sleep){
            System.out.println("Can't do that while sleeping.");
        }else{
        happiness += 2;//happiness go up
        if (happiness > 20) happiness = 20;
        hunger += 2;
        if (hunger > 20) hunger = 20;
        thirst += 2;
        if (thirst > 20) thirst = 20;
        energy -= 2;//energy go down
        if (energy < 0) energy = 0;
        System.out.println("You played with " + petName + ".");
        }
    }
}
