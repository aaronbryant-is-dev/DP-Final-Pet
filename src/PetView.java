import java.util.Scanner;

public class PetView {
    private final Scanner scanner;

    public PetView(){
        this.scanner = new Scanner(System.in);
    }

    public void hasPetMenu(){
        System.out.println("\n==============================");
        System.out.println("STATUS: | is wearing: " ); //petName /asleep or awake
        System.out.println("Hunger: "  " | Thirst:  " );
        System.out.println("Happiness: "  " | Energy: " );
        System.out.println("==============================");
        System.out.println("1. Feed ");
        System.out.println("2. Give water");
        System.out.println("3. Play with Pet");
        System.out.println("4. Put on/ take off shirt");
        System.out.println("5. Put on/ take off hat");
        System.out.println("6. Put on/ take off sunglasses");
        System.out.println("0. Exit");

    }
    public void noPetMenu(){
        System.out.println("\n--- Virtual Pet Sim ---");
        System.out.println("1. Create Pet");
        System.out.println("2. Exit");

    }
    public void createPetName(){
        System.out.print("Enter pet name: ");
        String petName = scanner.nextLine();
    }
    public void choiceInput(){
        System.out.print("Choice: ");
        String choice = scanner.nextLine();
    }
}
