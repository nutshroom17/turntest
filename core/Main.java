import controller.GameLoop;

public class Main{
    public static void main(String[] args) {
        GameLoop gameloop = new GameLoop();

        int result = gameloop.update();

        System.out.println("");
        System.out.println("==================");
        if(result == 0) {
            System.out.println("Defeat.");
        } else if(result == 1) {
            System.out.println("You win.");
        }
        System.out.println("==================");
    }
}