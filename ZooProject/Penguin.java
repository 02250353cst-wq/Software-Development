
public class Penguin extends Animal implements Walk, Swim {

    // Private properties
    private boolean isSwimming;
    private int walkSpeed;
    private int swimSpeed;

    // Default constructor
    public Penguin() {
        super("Penguin");
    }

    // Getter and Setter for isSwimming
    public boolean isSwimming() {
        return isSwimming;
    }

    public void setSwimming(boolean swimming) {
        isSwimming = swimming;
    }

    // Getter and Setter for walkSpeed
    public int getWalkSpeed() {
        return walkSpeed;
    }

    public void setWalkSpeed(int walkSpeed) {
        this.walkSpeed = walkSpeed;
    }

    // Getter and Setter for swimSpeed
    public int getSwimSpeed() {
        return swimSpeed;
    }

    public void setSwimSpeed(int swimSpeed) {
        this.swimSpeed = swimSpeed;
    }

    // Override eatingFood method
    @Override
    public void eatingFood() {
        System.out.println("Penguin: I am eating delicious fish");
    }

    // Implement eatingCompleted method
    @Override
    public void eatingCompleted() {
        System.out.println("I have eaten fish");
    }

    // Implement walking method
    @Override
    public void walking() {
        System.out.println("Penguin: I am walking at the speed of "
                + walkSpeed + " mph");
    }

    // Implement swimming method
    @Override
    public void swimming() {
        System.out.println("Penguin: I am swimming at the speed of "
                + swimSpeed + " nautical miles per hour");
    }
}
