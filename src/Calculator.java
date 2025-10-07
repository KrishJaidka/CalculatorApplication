import java.util.Scanner;

class Calculator {
    void add(int a, int b){
        System.out.println("Addition of "+a+" and "+b+" is "+(a+b));
    }
    void add(double a, double b){
        System.out.println("Addition of "+a+" and "+b+" is "+(a+b));
    }
    void add(int a, int b, int c){
        System.out.println("Addition of "+a+", "+b+" and "+c+" is "+(a+b+c));
    }
    void subtract(int a, int b){
        System.out.println("Subtraction of "+b+" from "+a+" is "+(a-b));
    }
    void multiply(double a, double b){
        System.out.println("Product of "+a+" and "+b+" is "+(a*b));
    }
    void divide(double a, double b){
        if (b==0){
            System.out.println("ERROR! cannot divide a number by 0");
            return;
        }
        System.out.println("Division of "+a+" by "+b+" is "+(a/b));
    }
}

class UserInterface{
    Scanner input = new Scanner(System.in);
    Calculator calc = new Calculator();

    void mainMenu(){
        while(true) {
            System.out.println("======== MENU ========");
            System.out.println("1) Addition");
            System.out.println("2) Subtraction");
            System.out.println("3) Multiplication");
            System.out.println("4) Division");
            System.out.println("5) Exit");
            System.out.println("======================");
            System.out.print("Choose an option: ");
            try {
                int opt = input.nextInt();

                switch (opt){
                    case 1:
                        performAddition();
                        break;
                    case 2:
                        performSubtraction();
                        break;
                    case 3:
                        performMultiplication();
                        break;
                    case 4:
                        performDivision();
                        break;
                    case 5:
                        System.out.println("Exiting program...");
                        return;
                    default:
                        System.out.println("Invalid option!");
                }
            } catch (Exception e) {
                System.out.println("Invalid input");
                input.nextLine();
            }
        }
    }

    void performAddition(){
        try {
            System.out.println("Choose addition type:");
            System.out.println("1) Add two integers");
            System.out.println("2) Add two decimal numbers");
            System.out.println("3) Add three integers");
            System.out.print("Enter an option: ");
            int opt = input.nextInt();
            try {
                switch(opt){
                    case 1: { //must be enclosed in braces if we need to use same variable name in each case.
                        System.out.print("Enter number 1: ");
                        int a = input.nextInt();
                        System.out.print("Enter number 2: ");
                        int b = input.nextInt();
                        calc.add(a, b);
                        break;
                    }

                    case 2: {
                        System.out.print("Enter number 1: ");
                        double a = input.nextDouble();
                        System.out.print("Enter number 2: ");
                        double b = input.nextDouble();
                        calc.add(a, b);
                        break;
                    }

                    case 3: {
                        System.out.print("Enter number 1: ");
                        int a = input.nextInt();
                        System.out.print("Enter number 2: ");
                        int b = input.nextInt();
                        System.out.print("Enter number 3: ");
                        int c = input.nextInt();
                        calc.add(a, b, c);
                        break;
                    }

                    default:
                        System.out.println("Invalid option");
                }
            } catch (Exception e) {
                System.out.println("Invalid input!");
                input.nextLine();
            }

        } catch(Exception e){
            System.out.println("Invalid option!");
            input.nextLine();
        }
    }

    void performSubtraction(){
        try {
            System.out.print("Enter number 1: ");
            int a = input.nextInt();
            System.out.print("Enter number 2: ");
            int b = input.nextInt();
            calc.subtract(a, b);

        } catch (Exception e) {
            System.out.println("Invalid input!");
            input.nextLine();
        }
    }

    void performMultiplication(){
        try {
            System.out.print("Enter number 1: ");
            double a = input.nextDouble();
            System.out.print("Enter number 2: ");
            double b = input.nextDouble();
            calc.multiply(a,b);

        } catch (Exception e) {
            System.out.println("Invalid input!");
            input.nextLine();
        }
    }

    void performDivision(){
        try {
            System.out.print("Enter number 1: ");
            double a = input.nextDouble();
            System.out.print("Enter number 2: ");
            double b = input.nextDouble();
            calc.divide(a,b);

        } catch (Exception e) {
            System.out.println("Invalid input!");
            input.nextLine();
        }
    }

    public static void main(String[] args) {
        UserInterface ui = new UserInterface();
        ui.mainMenu();
    }
}
