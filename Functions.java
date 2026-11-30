import java.util.ArrayList;
import java.util.Scanner;

public class Functions {
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Food> foods = new ArrayList<>();
    private double totalFoodPrices = 0.0;
    private Scanner sc = new Scanner(System.in);

    private User currentUser() {
        if (users.isEmpty()) {
            System.out.println("No user yet.");
            return null;
        }
        if (users.size() == 1) return users.get(0);
        for (int i = 0; i < users.size(); i++) {
            System.out.println((i + 1) + ". " + users.get(i).name);
        }
        int choice = sc.nextInt();
        sc.nextLine();
        return users.get(choice - 1);
    }

    public double feetToCM(double feet, double inches) {
        double totalInches = feet * 12 + inches;
        return totalInches * 2.54;
    }

    public void printOverview() {
        System.out.println("Users: " + users.size() + " | Foods: " + foods.size() + " | Total Prices: $" + String.format("%.2f", totalFoodPrices));
        for (User u : users) System.out.println(u);
    }

    public void addProfile() {
        System.out.println("1. NewUser  2. UserGoals");
        int type = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Sex (M/F): ");
        String sex = sc.nextLine().trim();
        System.out.print("Weight (lbs): ");
        double weight = sc.nextDouble();
        System.out.print("enter your height: feet: ");
        double feet = sc.nextDouble();
        System.out.print("inches: ");
        double inches = sc.nextDouble();
        sc.nextLine();
        double heightIn = feet * 12 + inches;
        feetToCM(feet, inches);
        System.out.print("Exercise minutes per day: ");
        double mins = sc.nextDouble();
        sc.nextLine();

        String activity = mins >= 90 ? "VERY_ACTIVE"
                : mins >= 60 ? "ACTIVE"
                : mins >= 30 ? "MODERATE"
                : mins >= 15 ? "LIGHT" : "SEDENTARY";

        if (type == 1) {
            users.add(new NewUser(name, age, sex, weight, heightIn, activity));
            return;
        }

        System.out.println("1. LOSE  2. MAINTAIN  3. GAIN");
        int g = sc.nextInt();
        sc.nextLine();
        String goal = g == 1 ? "LOSE" : g == 3 ? "GAIN" : "MAINTAIN";
        double rate = 0;
        if (!goal.equals("MAINTAIN")) {
            System.out.print("Weekly rate (lbs): ");
            rate = sc.nextDouble();
            sc.nextLine();
        }
        users.add(new UserGoals(name, age, sex, weight, heightIn, activity, goal, rate));
    }

    public void viewProfile() {
        User u = currentUser();
        if (u != null) System.out.println(u);
    }

    public void addCustomFood() {
        System.out.print("Food name: ");
        String name = sc.nextLine().trim();
        System.out.print("Calories: ");
        double cal = sc.nextDouble();
        System.out.print("Protein (g): ");
        double pro = sc.nextDouble();
        System.out.print("Fat (g): ");
        double fat = sc.nextDouble();
        System.out.print("Carbs (g): ");
        double carbs = sc.nextDouble();
        System.out.print("Price ($): ");
        double price = sc.nextDouble();
        sc.nextLine();
        foods.add(new Food(name, cal, pro, fat, carbs, price, true));
    }

    // unfinished
    public void deleteCustomFood() {
        System.out.print("Enter food to delete: ");
    }

    public void changeGoal() {
        User u = currentUser();
        if (u == null) return;
        System.out.println("1. LOSE  2. MAINTAIN  3. GAIN");
        int g = sc.nextInt();
        sc.nextLine();
        String goal = g == 1 ? "LOSE" : g == 3 ? "GAIN" : "MAINTAIN";
        double rate = 0;
        if (!goal.equals("MAINTAIN")) {
            System.out.print("Weekly rate (lbs): ");
            rate = sc.nextDouble();
            sc.nextLine();
        }
        UserGoals ug = new UserGoals(u.name, u.age, u.sex, u.weightLbs, u.heightInches, u.activityLevel, goal, rate);
        ug.budget = u.budget;
        ug.consumedCalories = u.consumedCalories;
        users.set(users.indexOf(u), ug);
    }

    public void calcRemainingCalories() {
        User u = currentUser();
        if (u != null) System.out.println("Remaining: " + Math.round(u.calculateTargetCalories() - u.consumedCalories) + " kcal");
    }

    // unfinished
    public void findCalorieRange() {
        System.out.print("Max calories: ");
        double maxCal = sc.nextDouble();
       
    }

    public void changeWeight() {
        User u = currentUser();
        if (u != null) {
            System.out.print("New weight (lbs): ");
            u.weightLbs = sc.nextDouble();
            sc.nextLine();
        }
    }

    public void changeAge() {
        User u = currentUser();
        if (u != null) {
            System.out.print("New age: ");
            u.age = sc.nextInt();
            sc.nextLine();
        }
    }

    public void addBudget() {
        User u = currentUser();
        if (u != null) {
            System.out.print("Add budget ($): ");
            u.budget += sc.nextDouble();
            sc.nextLine();
        }
    }

    public void addPrice() {
        System.out.print("Price ($): ");
        totalFoodPrices += sc.nextDouble();
        sc.nextLine();
    }

    public void calculateProtein() {
        User u = currentUser();
        if (u != null) System.out.println("Protein: " + String.format("%.1f", u.weightLbs * 0.8) + " g");
    }

    public void calculateBMR() {
        User u = currentUser();
        if (u != null) System.out.println("BMR: " + Math.round(u.computeBMR()) + " kcal");
    }

    public void calculateTDEE() {
        User u = currentUser();
        if (u != null) System.out.println("TDEE: " + Math.round(u.computeTDEE()) + " kcal");
    }
}
