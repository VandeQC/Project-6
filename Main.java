//import java.time.*;
import java.util.Scanner;

public class Main{
    public static void main(String args[]) {
        Functions fn = new Functions();
        //int workoutTime = 0;
        char choice = ' ';
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to your Fitness Tracker!");

        while (choice != 'Q'){

        System.out.println("\nPlease select one of the following options so we can help your fitness journey!");

        System.out.println("Enter 'p' to enter profile settings.");
        System.out.println("Enter 'f' to enter food options.");
        System.out.println("Enter 'b' to edit personal stats.");
        System.out.println("Enter 'm' to edit money.");
        System.out.println("Enter 'c' to do a calculation.");
        
        System.out.println("Or enter Q to exit.");

        choice = scanner.next().toUpperCase().charAt(0);

        switch (choice){
            case 'P':{
                System.out.println("Now entering: Profile Settings.\n");
                char choiceP = ' ';

                while (choiceP != 'Q'){
                System.out.println("Enter 'n' to create a new profile.");
                //System.out.println("Enter 't' to make a guest calculation.");
                System.out.println("Enter 'o' to view your profile overview.");
                System.out.println("Enter 'v' to view your profile.");
                System.out.println("Or enter 'q' to return to the Main Menu.");
                
                    choiceP = scanner.next().toUpperCase().charAt(0);

                    switch(choiceP){
                        case 'N':{
                            System.out.println("Creating new profile...\n");
                            fn.addProfile();

                            continue;
                        }
                        // case 'T':{
                        //     System.out.println("Making a guest calculation...\n");
                        //     //Don't have a function for this...Not sure what to do here
                        //     continue;
                        // }
                        case 'O':{
                            System.out.println("Printing profile overview(s)...\n");
                            fn.printOverview();

                            continue;
                        }
                        case 'V':{
                            System.out.println("Viewing profile(s)...\n");
                            fn.viewProfile();

                            continue;
                        }
                        case 'Q':{
                            System.out.println("Returning to Main Menu...\n");
                            break;
                        }
                        default:{
                            System.out.println("Invalid choice entered, Please try a valid choice.(N, O, V, Q)\n");
                            continue;
                        }
                    }
                }
                continue;
            }

            case 'F':{
                System.out.println("Now entering: Food Commands.\n");
                char choiceF = ' ';
                while (choiceF != 'Q'){
                System.out.println("Enter 'a' to add a custom meal to your diet.");
                System.out.println("Enter 'e' to edit a custom meal.");
                System.out.println("Enter 'd' to delete a custom meal.");
                System.out.println("Enter 'v' to view all food.");
                System.out.println("Enter 'c' to search for food in a specific calorie range.");
                System.out.println("Or enter 'q' to return to the Main Menu.");
             
                choiceF = scanner.next().toUpperCase().charAt(0);

                switch (choiceF){
                    case 'A':{
                        System.out.println("Adding custom meal...\n");
                        fn.addCustomFood();
                        continue;
                    }

                    case 'E':{
                        System.out.println("Editing custom meal...\n");
                        fn.changeFood();
                        continue;
                    }

                    case 'D':{
                        System.out.println("Deleting custom meal...\n");
                        fn.deleteFood();
                        continue;
                    }
                    case 'C':{
                        System.out.println("Finding food in desired calorie range...\n");
                        fn.findCalorieRange();
                        continue;
                    }
                    case 'V':{
                        System.out.println("Viewing all food...\n");
                        fn.viewFoods();
                        continue;
                    }
                    case 'Q':{
                        System.out.println("Returning to Main Menu...\n");
                        break;
                    }

                    default:{
                            System.out.println("Invalid choice entered, Please try a valid choice.(A, D, C, V, Q)");
                            continue;
                        }
                }
                }
                continue;
            }

            case 'B':{
                System.out.println("Now entering: Personal Info.\n");
                char choiceB = ' ';
                while (choiceB != 'Q'){
                    //System.out.println("Enter 'h' to edit your height.");
                    System.out.println("Enter 'w' to edit your weight.");
                    System.out.println("Enter 'a' to edit your age.");
                    //System.out.println("Enter 'l' to edit your activity level.");
                    System.out.println("Enter 'g' to edit your goals.");
                    System.out.println("Or enter 'q' to return to the Main Menu.");

                    choiceB = scanner.next().toUpperCase().charAt(0);
                    switch(choiceB){
                        // case 'H':{
                        //     System.out.println("Updating Height...\n");
                        //     Functions.changeHeight();
                        //     continue;
                        // }

                        case 'W':{
                            System.out.println("Updating Weight...\n");
                            fn.changeWeight();
                            continue;
                        }

                        case 'A':{
                            System.out.println("Updating Age...\n");
                            fn.changeAge();
                            continue;
                        }

                        // case 'L':{
                        //     System.out.println("Updating activity level...\n");
                        //     //It seems we don't actually have a function for this.
                        //     continue;
                        // }

                        case 'G':{
                            System.out.println("Changing goal...\n");
                            fn.changeGoal();
                            continue;
                        }

                        case 'Q':{
                            System.out.println("Returning to main menu...\n");
                            break;
                        }

                        default:{
                            System.out.println("Invalid input, please try a valid input(H, W, A, L, G, Q).\n");
                            continue;
                        }
                    }
                }
                continue;
            }

            case 'M':{
                System.out.println("Now entering: Money Settings.\n");
                char choiceM = ' ';
                while (choiceM != 'Q'){
                System.out.println("Enter 'b' to add a budget.");
                System.out.println("Enter 'p' to add a price.");
                System.out.println("Or enter 'q' to return to the Main Menu.");

                choiceM = scanner.next().toUpperCase().charAt(0);

                switch (choiceM){
                    case'B':{
                        System.out.println("Setting Budget...\n");
                        fn.addBudget();
                        continue;
                    }

                    case'P':{
                        System.out.println("Adding Price...\n");
                        fn.addPrice();
                        continue;
                    }

                    case'Q':{
                        System.out.println("Returning to main menu...\n");
                        break; 
                    }

                    default:{
                        System.out.println("Invalid input, please try a valid input(P, B, Q).\n");
                        continue;
                    }
                }
                continue;
            }
            }

            case 'C':{
                System.out.println("Now entering: Calculations.\n");
                char choiceC = ' ';
                while (choiceC != 'Q'){
                    //System.out.println("Enter 'e' to calculate your exercise.");
                    System.out.println("Enter 'p' to calculate your protein intake.");
                    System.out.println("Enter 'b' to calculate your BMR.");
                    System.out.println("Enter 't' to calculate your TDEE.");
                    System.out.println("Or enter 'q' to return to the Main Menu.");

                    choiceC = scanner.next().toUpperCase().charAt(0);

                    switch (choiceC){
                        // case'E':{
                        //     System.out.println("Calculating Exercise...\n");
                        //     Functions.calculateExercise();
                        //     continue;
                        // }

                        case'P':{
                            System.out.println("Calculating Protein...\n");
                            fn.calculateProtein();
                            continue;
                        }

                        case'B':{
                            System.out.println("Calculating BMR...\n");
                            fn.calculateBMR();
                            continue;
                            
                        }

                        case'T':{
                            System.out.println("Calculating TDEE...\n");
                            fn.calculateTDEE();
                            continue;
                            
                        }

                        case 'Q':{
                            System.out.println("Returning to main menu...\n");
                            break;
                        }

                        default:{
                            System.out.println("Invalid input, please try a valid input(E, P, B, T, Q).\n");
                            continue;
                        }
                    }
                }
        continue;
            }

            case 'Q':{
                System.out.println("Exit option selected, exiting program...");
                break;
            }

            default:{
                System.out.println("Invalid choice. Please try a valid choice(P, F, B, M, C, Q).");
                continue;
            }
        }
    }
        
        scanner.close();        
    }
}