public class PetControl {
    private PetView theView;
    private PetModel theModel;

    public PetControl(PetView theView, PetModel theModel){
        this.theModel = theModel;
        this.theView = theView;
    }
    public void start(){
        boolean running = true;
        while (running){
            if (!theModel.hasPet()){
                theView.noPetMenu();
                String choice = theView.choiceInput();
                if (choice.isEmpty()){
                    theView.displayMessage("Error: Please enter a command.");
                    continue;
                }
                switch (choice){
                    case "1":
                        String petName = theView.createPetName();
                        System.out.println(petName + " has been born.");
                        theView.hasPetMenu();
                        break;
                    case "0":
                        theView.displayMessage("Shutting down.");
                        running = false;
                        break;
                }
                if (theModel.hasPet()){
                        theModel.getName();
                        theModel.getThirst();
                        theModel.getHunger();
                        theModel.getHappiness();
                        theModel.getEnergy();
                        theModel.hatOn();
                        theModel.glassesOn();
                        theModel.shirtOn();
                        switch (choice){
                            case "1":
                                theModel.feed();
                        }



                }
            }

        }
    }
}
