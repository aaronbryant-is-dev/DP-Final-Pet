import java.util.Scanner;

public class PetView {
    private final Scanner scanner;

    public PetView(){
        this.scanner = new Scanner(System.in);
    }

    public void hasPetMenu(){

        System.out.println("\n=== Virtual Pet Menu ===");
        System.out.println("1. Feed ");
        System.out.println("2. Give water");
        System.out.println("3. Play with Pet");
        System.out.println("4. Put on/ take off shirt");
        System.out.println("5. Put on/ take off hat");
        System.out.println("6. Put on/ take off sunglasses");
        System.out.println("0. Exit");

    }
    public void noPetMenu(){
        System.out.println("\n=== Virtual Pet Menu ===");
        System.out.println("1. Create Pet");
        System.out.println("0. Exit");

    }
    public String createPetName(){
        System.out.print("Enter pet name: ");
        if (scanner.hasNextLine()){
            return scanner.nextLine();
        }
        return "";
    }
    public String choiceInput(){
        System.out.print("Choice: ");
        if (scanner.hasNextLine()){
            return scanner.nextLine();
        }
        return "";
    }

    public void displayMessage(String msg) {
        System.out.println(msg);
    }
}
