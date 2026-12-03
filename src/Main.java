import java.net.StandardSocketOptions;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PetModel theModel = new PetModel();
        PetView theView = new PetView();
        PetControl viPet = new PetControl(theView, theModel);

        viPet.start();


    }
}