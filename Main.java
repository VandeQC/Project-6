import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Functions fn = new Functions();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1.Overview 2.Add Profile 3.View Profile 4.Add Food 5.Delete Food 6.Change Goal");
            System.out.println("7.Remaining Cal 8.Calorie Range 9.Change Weight 10.Change Age 11.Add Budget");
            System.out.println("12.Add Price 13.Protein 14.BMR 15.TDEE 16.Feet->CM 0.Exit");
            int c = sc.nextInt();
            sc.nextLine();
            switch (c) {
                case 1 -> fn.printOverview();
                case 2 -> fn.addProfile();
                case 3 -> fn.viewProfile();
                case 4 -> fn.addCustomFood();
                case 5 -> fn.deleteCustomFood();
                case 6 -> fn.changeGoal();
                case 7 -> fn.calcRemainingCalories();
                case 8 -> fn.findCalorieRange();
                case 9 -> fn.changeWeight();
                case 10 -> fn.changeAge();
                case 11 -> fn.addBudget();
                case 12 -> fn.addPrice();
                case 13 -> fn.calculateProtein();
                case 14 -> fn.calculateBMR();
                case 15 -> fn.calculateTDEE();
                case 16 -> {
                    System.out.print("enter your height: feet: ");
                    double feet = sc.nextDouble();
                    System.out.print("inches: ");
                    double inches = sc.nextDouble();
                    sc.nextLine();
                    System.out.println(fn.feetToCM(feet, inches) + " cm");
                }
                case 0 -> { return; }
            }
        }
    }
}