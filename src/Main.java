import java.util.Scanner;

public class Main {
    public static  void  main(String[] args){
        Scanner sc = new Scanner(System.in);
        Calculator calculator = new Calculator();

        while(true) {
            System.out.println("Choose operation (+, -, *, /): ");
            String s = sc.next();

            System.out.println("Enter number of numbers: ");
            int n = sc.nextInt();

            while (n <= 0) {
                System.out.println("Invalid input size. Enter again: ");
                n = sc.nextInt();
            }

            double[] arr = new double[n];
            System.out.println("Enter the numbers: ");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextDouble();
            }

            double result = switch (s) {
                case "+" -> calculator.add(arr);
                case "-" -> calculator.subtract(arr);
                case "*" -> calculator.multiply(arr);
                case "/" -> calculator.divide(arr);
                default -> {
                    System.out.println("Invalid operation");
                    yield 0;
                }
            };
            System.out.println("Result = " + result);

            System.out.println("History:");
            calculator.printHistory();

            System.out.println("Do you want to clear history? (yes/no)");
            String choice = sc.next();
            if(choice.equalsIgnoreCase("yes")){
                calculator.deleteHistory();
            }

            System.out.println("Do you want to continue? (yes/no)");
            choice = sc.next();

            if(choice.equalsIgnoreCase("no")) break;
        }
    }
}
