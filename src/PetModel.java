public class PetModel {
    //add: thirst system
    //sleep state
    //clothing system - decorator wear shirt, hat, and sunglasses
    //mood system - observer/push notification
    String petName = "";
    private int hunger = 10;
    private int thirst = 10;
    private int happiness = 10;
    private int energy = 10;
    private boolean sleep;
    //if energy < 2 sleep
    private boolean hasPet = false;

    public PetModel(){
        
    }
    public void sleepStatus(){
        if (energy < 2){
            sleep = true;
        }
    }
    public void mood(){}

    public void feed(){
        if (sleep == true){
            System.out.println("Can't do that right now. Sleeping.");
        }
    }

    public void giveWater(){

    }

    public void play(){}
}
