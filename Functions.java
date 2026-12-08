import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Functions {
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Food> foods = new ArrayList<>();
    private double totalFoodPrices = 0.0;
    private Scanner sc = new Scanner(System.in);

    // Constructor to load foods from CSV when the Functions object is created (newly added)
    public Functions() {
        loadFoodsFromCsv();
    }

    private void loadFoodsFromCsv() {
        try (BufferedReader br = new BufferedReader(new FileReader("FoodList.csv"))) {
            br.readLine(); // Skip the header
            String line;

            while ((line = br.readLine()) != null) {
                String[] columns = line.split(",");

                foods.add(new Food(
                        columns[0],
                        Double.parseDouble(columns[1]),
                        Double.parseDouble(columns[2]),
                        Double.parseDouble(columns[3]),
                        Double.parseDouble(columns[4]),
                        Double.parseDouble(columns[5]),
                        Boolean.parseBoolean(columns[6])
                ));
                saveFoodsToCsv(); // Save the loaded foods to CSV
            }
            
        } catch (IOException e) {
            System.out.println("Could not read FoodList.csv: " + e.getMessage());
        }
        
}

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

    // View all foods in the list (newly added)
    public void viewFoods() {
        try (BufferedReader br = new BufferedReader(new FileReader("FoodList.csv"))) {
            br.readLine(); // Skip the header line
            String line;

            while ((line = br.readLine()) != null) {
                String[] columns = line.split(",");
                System.out.println("Name: " + columns[0] + ", Calories: " + columns[1] 
                                + ", Protein: " + columns[2] + ", Fat: " + columns[3] 
                                + ", Carbs: " + columns[4] + ", Price: $" + columns[5]);
            }
        } catch (IOException e) {
            System.out.println("Error reading FoodList.csv: " + e.getMessage());
        }
    }

    public void deleteFood() {
        System.out.print("Please enter food name to delete: ");
        String name = sc.nextLine().toLowerCase().trim();

        for (int i = 0; i < foods.size(); i++) {
            if (foods.get(i).getName().toLowerCase().equals(name)) {
                foods.remove(i);
                saveFoodsToCsv(); // Save changes to CSV
                System.out.println("Food deleted successfully.");
                return;
            }
        }

        System.out.println("Food not found.");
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
        System.out.println("1. New User  2. New User + UserGoals");
        int type = sc.nextInt();
        if (type != 1 && type != 2) {
            System.out.println("Invalid choice. Please select 1 or 2.");
            return;
        }
        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Age: ");
        int age = sc.nextInt();
        if (age <= 0) {
            System.out.println("Invalid age. Age must be a positive integer.");
            return;
        }
        sc.nextLine();
        System.out.print("Sex (M/F): ");
        String sex = sc.nextLine().trim();
        if (!sex.equalsIgnoreCase("M") && !sex.equalsIgnoreCase("F")) {
            System.out.println("Invalid sex. Please enter 'M' or 'F'.");
            return;
        }
        System.out.print("Weight (lbs): ");
        double weight = sc.nextDouble();
        if (weight <= 0) {
            System.out.println("Invalid weight. Weight must be a positive number.");
            return;
        }
        System.out.print("enter your height: feet: ");
        double feet = sc.nextDouble();
        if (feet <= 0) {
            System.out.println("Invalid height. Feet must be a positive number.");
            return;
        }
        System.out.print("inches: ");
        double inches = sc.nextDouble();
        if (inches < 0 || inches >= 12) {
            System.out.println("Invalid inches. Please enter a value between 0 and 12.");
            return;
        }
        sc.nextLine();
        double heightIn = feet * 12 + inches;
        feetToCM(feet, inches);
        System.out.print("Exercise minutes per day: ");
        double mins = sc.nextDouble();
        if (mins < 0) {
            System.out.println("Invalid exercise minutes. Please enter a non-negative number.");
            return;
        }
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

    // Add a new custom food to the list and save it to the CSV file (newly added)
    public void addCustomFood() {
        System.out.print("Food name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Food name cannot be empty.");
            return;
        } 
        for (Food f : foods) {
            if (f.getName().equalsIgnoreCase(name)) {
                System.out.println("Food already exists.");
                return;
            }
        }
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
        if (cal <= 0 || pro < 0 || fat < 0 || carbs < 0 || price <= 0) {
            System.out.println("Invalid input. All values must be positive and above zero.");
            return;
        }else{
            foods.add(new Food(name, cal, pro, fat, carbs, price, true));
            saveFoodsToCsv(); // Save the new food to CSV
            System.out.println("Custom food added successfully.\n");
        }
    }

    public void changeFood() {
        System.out.print("Please enter food name: ");
        String name = sc.nextLine().trim();

        for (Food f : foods) {
            if (f.getName().equalsIgnoreCase(name)) {
                System.out.print("New name: ");
                f.setName(sc.nextLine().trim());

                System.out.print("New calories: ");
                f.setCalories(sc.nextDouble());

                System.out.print("New protein (g): ");
                f.setProteinGrams(sc.nextDouble());

                System.out.print("New fat (g): ");
                f.setFatGrams(sc.nextDouble());

                System.out.print("New carbs (g): ");
                f.setCarbGrams(sc.nextDouble());

                System.out.print("New price ($): ");
                f.setPrice(sc.nextDouble());
                sc.nextLine(); // Consume the leftover newline
                saveFoodsToCsv(); // Save changes to CSV

                return;
            }
        }

    System.out.println("Food not found.");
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

////////////////////////////////////// unfinished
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

    public void calculateMacros() {
    User u = currentUser();
    if (u == null) {
        System.out.println("No active user found.");
        return;
    }

    double baseCalories = u.computeTDEE();
    double proteinGrams = u.weightLbs * 0.8;
    double fatGrams = (baseCalories * 0.25) / 9.0;
    double carbGrams = Math.max(
            0.0,
            (baseCalories - (proteinGrams * 4.0) - (fatGrams * 9.0)) / 4.0
    );

    System.out.println("Protein: " + String.format("%.1f", proteinGrams) + " g");
    System.out.println("Fat:     " + String.format("%.1f", fatGrams) + " g");
    System.out.println("Carbs:   " + String.format("%.1f", carbGrams) + " g");
    }

    

    public void calculateBMR() {
        User u = currentUser();
        if (u != null) System.out.println("BMR: " + Math.round(u.computeBMR()) + " kcal");
    }

    public void calculateTDEE() {
        User u = currentUser();
        if (u != null) System.out.println("TDEE: " + Math.round(u.computeTDEE()) + " kcal");
    }

    // Save the current list of foods to the CSV file (newly added)
    private void saveFoodsToCsv() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("FoodList.csv"))) {
            bw.write("Name,Calories,Protein,Fat,Carbs,Price,Custom\n");
            for (Food f : foods) {
                bw.write(f.getName() + "," 
                        + f.getCalories() + "," 
                        + f.getProteinGrams() + "," 
                        + f.getFatGrams() + "," 
                        + f.getCarbGrams() + "," 
                        + f.getPrice() + "," +
                        f.isCustom() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error writing to FoodList.csv: " + e.getMessage());
        }
    }
}
