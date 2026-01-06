import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in) ;

        //first question
                System.out.println("Youre in a maze do you go right or left");
                String choice = scanner.nextLine();
        if (choice.equalsIgnoreCase("right")) { // ignore case ("Fight" or "fight")
            System.out.println("You see the end of the maze and return home safely .");
        } else {
            System.out.println(" A tall tree falls on you and youre adventure ends .");
        }


        System.out.println("The adventure is over Play Again ?");

        scanner.close();






    }
    }
