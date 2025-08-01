import java.util.InputMismatchException;
import java.util.Scanner;

public class Counter {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        boolean validInput;
        int firstNumber, secondNumber;

        do{
            try {
                System.out.print("Type in the first number: ");
                firstNumber = sc.nextInt();
                System.out.print("Type in the second number: ");
                secondNumber = sc.nextInt();

                checkParams(firstNumber, secondNumber);
                validInput = true;

                count(firstNumber, secondNumber);
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer.");
                sc.nextLine();
                validInput = false;
            } catch (IncorrectParamsException e) {
                System.out.println("Error: the first number must be lower than the second.");
                validInput = false;
            }
        } while (!validInput);

        sc.close();
    }

    static void count(int paramOne, int paramTwo){
        for(int i = 1; i <= (paramTwo - paramOne); i++  ){
            System.out.println("Printing number " + i);
        }
    }

    static void checkParams(int paramOne, int paramTwo) throws IncorrectParamsException{
        if(paramOne > paramTwo){
            throw new IncorrectParamsException();
        }
    }
}
