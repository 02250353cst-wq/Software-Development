
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // For getting input
        Scanner keyboard = new Scanner(System.in);

        // For loop continuation - 1 represents true
        int continueOuterLoop = 1;
        int continueInnerLoop = 1;

        // For menu choice
        int menuChoice = 1;

        // Create animal objects
        Tiger tigerObject = new Tiger();
        Dolphin dolphinObject = new Dolphin();
        Penguin penguinObject = new Penguin();

        // Main Zoo menu
        do {
            switch (animalChoiceMenu(keyboard)) {

                // TIGER
                case 1:
                    do {
                        System.out.println("The animal which is chosen is : "
                                + tigerObject.getNameOfAnimal());

                        menuChoice = animalDetailsManipulationMenu(keyboard, tigerObject);

                        switch (menuChoice) {

                            case 1:
                                System.out.println("Enter number of stripes:");
                                tigerObject.setNumberOfStripes(keyboard.nextInt());

                                System.out.println("Enter speed:");
                                tigerObject.setSpeed(keyboard.nextInt());

                                System.out.println("Enter sound level of roar:");
                                tigerObject.setSoundLevelOfRoar(keyboard.nextInt());

                                System.out.println("Enter age:");
                                tigerObject.setAge(keyboard.nextInt());

                                System.out.println("Enter weight:");
                                tigerObject.setWeight(keyboard.nextInt());

                                System.out.println("Enter height:");
                                tigerObject.setHeight(keyboard.nextInt());
                                break;

                            case 2:
                                System.out.println("Number of stripes: "
                                        + tigerObject.getNumberOfStripes());
                                System.out.println("Speed: "
                                        + tigerObject.getSpeed());
                                System.out.println("Sound level of roar: "
                                        + tigerObject.getSoundLevelOfRoar());
                                System.out.println("Age: "
                                        + tigerObject.getAge());
                                System.out.println("Weight: "
                                        + tigerObject.getWeight());
                                System.out.println("Height: "
                                        + tigerObject.getHeight());
                                break;

                            case 3:
                                tigerObject.walking();
                                break;

                            case 4:
                                tigerObject.eatingFood();
                                tigerObject.eatingCompleted();
                                break;

                            default:
                                System.out.println("Invalid choice");
                        }

                        System.out.println("Continue with this animal? (Enter 1 for yes/ 2 for no):");
                        continueInnerLoop = keyboard.nextInt();

                    } while (continueInnerLoop == 1);

                    break;

                // DOLPHIN
                case 2:
                    do {
                        System.out.println("The animal which is chosen is : "
                                + dolphinObject.getNameOfAnimal());

                        menuChoice = animalDetailsManipulationMenu(keyboard, dolphinObject);

                        switch (menuChoice) {

                            case 1:
                                System.out.println("Enter dolphin color:");
                                dolphinObject.setColor(keyboard.next());

                                System.out.println("Enter swimming speed:");
                                dolphinObject.setSwimmingSpeed(keyboard.nextInt());

                                System.out.println("Enter age:");
                                dolphinObject.setAge(keyboard.nextInt());

                                System.out.println("Enter weight:");
                                dolphinObject.setWeight(keyboard.nextInt());

                                System.out.println("Enter height:");
                                dolphinObject.setHeight(keyboard.nextInt());
                                break;

                            case 2:
                                System.out.println("Color: "
                                        + dolphinObject.getColor());
                                System.out.println("Swimming speed: "
                                        + dolphinObject.getSwimmingSpeed());
                                System.out.println("Age: "
                                        + dolphinObject.getAge());
                                System.out.println("Weight: "
                                        + dolphinObject.getWeight());
                                System.out.println("Height: "
                                        + dolphinObject.getHeight());
                                break;

                            case 3:
                                dolphinObject.swimming();
                                break;

                            case 4:
                                dolphinObject.eatingFood();
                                dolphinObject.eatingCompleted();
                                break;

                            default:
                                System.out.println("Invalid choice");
                        }

                        System.out.println("Continue with this animal? (Enter 1 for yes/ 2 for no):");
                        continueInnerLoop = keyboard.nextInt();

                    } while (continueInnerLoop == 1);

                    break;

                // PENGUIN
                case 3:
                    do {
                        System.out.println("The animal which is chosen is : "
                                + penguinObject.getNameOfAnimal());

                        menuChoice = animalDetailsManipulationMenu(keyboard, penguinObject);

                        switch (menuChoice) {

                            case 1:
                                System.out.println("Enter walking speed:");
                                penguinObject.setWalkSpeed(keyboard.nextInt());

                                System.out.println("Enter swimming speed:");
                                penguinObject.setSwimSpeed(keyboard.nextInt());

                                System.out.println("Enter age:");
                                penguinObject.setAge(keyboard.nextInt());

                                System.out.println("Enter weight:");
                                penguinObject.setWeight(keyboard.nextInt());

                                System.out.println("Enter height:");
                                penguinObject.setHeight(keyboard.nextInt());
                                break;

                            case 2:
                                System.out.println("Is swimming: "
                                        + penguinObject.isSwimming());
                                System.out.println("Walking speed: "
                                        + penguinObject.getWalkSpeed());
                                System.out.println("Swimming speed: "
                                        + penguinObject.getSwimSpeed());
                                System.out.println("Age: "
                                        + penguinObject.getAge());
                                System.out.println("Weight: "
                                        + penguinObject.getWeight());
                                System.out.println("Height: "
                                        + penguinObject.getHeight());
                                break;

                            case 3:
                                System.out.println("Choose penguin movement:");
                                System.out.println("1. Walking");
                                System.out.println("2. Swimming");
                                int movementChoice = keyboard.nextInt();

                                if (movementChoice == 1) {
                                    penguinObject.setSwimming(false);
                                    penguinObject.walking();
                                } else if (movementChoice == 2) {
                                    penguinObject.setSwimming(true);
                                    penguinObject.swimming();
                                } else {
                                    System.out.println("Invalid movement choice");
                                }
                                break;

                            case 4:
                                penguinObject.eatingFood();
                                penguinObject.eatingCompleted();
                                break;

                            default:
                                System.out.println("Invalid choice");
                        }

                        System.out.println("Continue with this animal? (Enter 1 for yes/ 2 for no):");
                        continueInnerLoop = keyboard.nextInt();

                    } while (continueInnerLoop == 1);

                    break;

                default:
                    System.out.println("Sorry no such animal available.");
            }

            System.out.println("Continue main Zoo menu? (Enter 1 for yes/ 2 for no):");
            continueOuterLoop = keyboard.nextInt();

        } while (continueOuterLoop == 1);

        keyboard.close();
    }

    // Animal choice menu
    private static int animalChoiceMenu(Scanner keyboard) {
        int choiceGivenByUser;

        System.out.println("******* ZOO ANIMAL choice menu ******");
        System.out.println("1. Tiger");
        System.out.println("2. Dolphin");
        System.out.println("3. Penguin");

        System.out.println("Enter choice of animal:");
        choiceGivenByUser = keyboard.nextInt();

        return choiceGivenByUser;
    }

    // Animal details manipulation menu
    private static int animalDetailsManipulationMenu(Scanner keyboard, Animal animal) {
        int choiceGivenByUser;

        System.out.println("******* ANIMAL details menu for: "
                + animal.getNameOfAnimal() + " ******");
        System.out.println("1. Set properties");
        System.out.println("2. Display properties");
        System.out.println("3. Display movement");
        System.out.println("4. Display eating");

        System.out.println("Enter choice (1-4):");
        choiceGivenByUser = keyboard.nextInt();

        return choiceGivenByUser;
    }
}
