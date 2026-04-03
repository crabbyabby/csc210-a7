import java.util.Scanner;
import javax.management.RuntimeErrorException;

/**
 * 
 */
public class AnimalGuess {

    public static String getYesNo(Scanner scan) {
        while (true) {
            String response = scan.nextLine().trim().toUpperCase();
            if (response.equals("Y") || response.equals("YES")) {
                return "Y";
            } else if (response.equals("N") || response.equals("NO")) {
                return "N";
            } else {
                System.out.println("Please answer yes or no.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        DecisionTree tree = new DecisionTree("Mouse");
        boolean playAgain = true;

        while (playAgain) {
            System.out.println("Think of an animal.");
            System.out.println("I'll try to guess it.");

            DecisionTree current = tree;
            while (current.getLeft() != null && current.getRight() != null) {
                System.out.println(current.getData());
                String answer = getYesNo(scan);

                if (answer.equals("Y")) {
                    current = current.getLeft();
                } else {
                    current = current.getRight();
                }
            }

            System.out.println("Is your animal a " + current.getData() + "?");
            String guess = getYesNo(scan);

            if (guess.equals("Y")) {
                System.out.println("I guessed it!");
            } else {
                System.out.println("I got it wrong.");
                System.out.println("Please help me learn.");
                System.out.println("What was your animal?");
                String correctAnimal = scan.nextLine();

                System.out.println("Type a yes or no question that distinguishes a "
                        + correctAnimal + " from a " + current.getData());
                String question = scan.nextLine();

                System.out.println("Would you answer yes for " + correctAnimal + "?");
                String answer = getYesNo(scan);
                String oldAnimal = current.getData();
                current.setData(question);

                if (answer.equals("Y")) {
                    current.setLeft(new DecisionTree(correctAnimal));
                    current.setRight(new DecisionTree(oldAnimal));
                } else {
                    current.setLeft(new DecisionTree(oldAnimal));
                    current.setRight(new DecisionTree(correctAnimal));
                }
            }

            System.out.println("Play again?");
            String again = getYesNo(scan);
            playAgain = again.equals("Y");
        }

        scan.close();
    }
}

