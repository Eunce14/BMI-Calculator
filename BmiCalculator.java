//package BmiCalculator;
import java.util.Scanner;
import java.util.Locale;

public class BmiCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        System.out.println("===== BMI CALCULATOR =====");

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
		
		System.out.print("Enter your age: ");
		int age = scanner.nextInt();
		scanner.nextLine(); // clears buffer

		System.out.print("Enter your city: ");
		String city = scanner.nextLine();
		
		System.out.print("Enter your race: ");
		String race = scanner.nextLine();
				
				char repeat;

        do {
            int unitChoice = getUnitChoice(scanner);

            double weight = (unitChoice == 1)
                    ? getValidInput(scanner, "Enter weight in kilograms: ", 10, 600)
                    : getValidInput(scanner, "Enter weight in pounds: ", 22, 1300);

            double height = (unitChoice == 1)
                    ? getValidInput(scanner, "Enter height in meters: ", 0.5, 2.5)
                    : getValidInput(scanner, "Enter height in inches: ", 20, 100);

            double bmi = calculateBMI(unitChoice, weight, height);

            System.out.printf("\n%s, your BMI is: %.2f\n", name, bmi);

            // Show BMI category
            System.out.println("Category: " + getBMICategory(bmi));

            // Extra feedback
            giveAdvice(bmi);

            // Ask to repeat
            System.out.print("\nDo you want to calculate again? (Y/N): ");
            repeat = scanner.next().charAt(0);

        } while (repeat == 'Y' || repeat == 'y');

        System.out.println("\nThank you for using the BMI Calculator, " + name + "!");
    }

    public static int getUnitChoice(Scanner scanner) {
        int choice;

        while (true) {
            System.out.println("\nSelect preferred unit:");
            System.out.println("1. Metric (kg, m)");
            System.out.println("2. Imperial (lbs, in)");
            System.out.print("Enter 1 or 2: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();

                if (choice == 1 || choice == 2) {
                    break;
                } else {
                    System.out.println("Invalid choice. Please enter 1 or 2.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        return choice;
    }

    public static double getValidInput(Scanner scanner, String prompt, double min, double max) {
        double value;

        while (true) {
            System.out.print(prompt);

            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();

                if (value >= min && value <= max) {
                    break;
                } else {
                    System.out.printf("Enter value between %.1f and %.1f\n", min, max);
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
            }
        }
        return value;
    }

    public static double calculateBMI(int unitChoice, double weight, double height) {
        if (unitChoice == 1) {
            return weight / (height * height);
        } else {
            return (703 * weight) / (height * height); // FIXED
        }
    }

    public static String getBMICategory(double bmi) {
        if (bmi < 18.5) return "Underweight";
        else if (bmi < 24.9) return "Normal weight";
        else if (bmi < 29.9) return "Overweight";
        else return "Obese";
    }

    public static void giveAdvice(double bmi) {
        if (bmi < 18.5) {
            System.out.println("Advice: Consider a balanced diet and consult a professional.");
        } else if (bmi < 24.9) {
            System.out.println("Advice: Great job! Maintain your healthy lifestyle.");
        } else if (bmi < 29.9) {
            System.out.println("Advice: Consider regular exercise and healthy eating.");
        } else {
            System.out.println("Advice: It's recommended to consult a healthcare provider.");
			
		
        }
    }
}