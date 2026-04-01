package oop_4;

import java.util.*;

public class SignupApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\nPlease enter 1 for Sign up.");
            System.out.println("Please enter 2 for Quit.");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 2) {
                System.out.println("Thank you for using the Application.");
                break;
            } else if (choice == 1) {
                signup();
            }
        }
    }

    static void signup() {

        String name, mobile, password, confirm, dob;

        while (true) {

            System.out.print("Enter full name: ");
            name = sc.nextLine();

            if (name.length() <= 4) {
                System.out.println("Name must be more than 4 characters.");
                continue;
            }

            System.out.print("Enter mobile number: ");
            mobile = sc.nextLine();

            if (!mobile.matches("0\\d{9}")) {
                System.out.println("Mobile must be 10 digits and start with 0.");
                continue;
            }

            System.out.print("Enter password: ");
            password = sc.nextLine();

            if (!password.matches("[A-Za-z]+[@&]\\d+")) {
                System.out.println("Password format incorrect.");
                continue;
            }

            System.out.print("Confirm password: ");
            confirm = sc.nextLine();

            if (!password.equals(confirm)) {
                System.out.println("Passwords do not match.");
                continue;
            }

            System.out.print("Enter DOB (DD/MM/YYYY): ");
            dob = sc.nextLine();

            if (!dob.matches("\\d{2}/\\d{2}/\\d{4}")) {
                System.out.println("Invalid DOB format.");
                continue;
            }

            int year = Integer.parseInt(dob.substring(6));
            int age = 2026 - year;

            if (age < 21) {
                System.out.println("You must be at least 21 years old.");
                continue;
            }

            System.out.println("\nYou have successfully signed up!");
            break;
        }
    }
}