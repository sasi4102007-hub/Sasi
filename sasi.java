import java.util.Scanner;

public class sasisupermart {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String registeredName = "";
        String registeredEmail = "";
        String registeredPassword = "";

        boolean accountCreated = false;
        boolean loggedIn = false;

        while (true) {

            System.out.println("\n=================================");
            System.out.println("        sasisupermart");
            System.out.println("=================================");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Logout");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            
            if (choice == 1) {

                System.out.println("\n----- CREATE ACCOUNT -----");

                System.out.print("Enter Name: ");
                registeredName = sc.nextLine();

                System.out.print("Enter Email: ");
                registeredEmail = sc.nextLine();

                System.out.print("Enter Password: ");
                registeredPassword = sc.nextLine();

                System.out.print("Enter email again for verification: ");
                String verifyEmail = sc.nextLine();

                if (registeredEmail.equals(verifyEmail)) {

                    accountCreated = true;

                    System.out.println("\nAccount Created Successfully!");
                    System.out.println("Email Verified Successfully!");

                } else {

                    System.out.println("\nEmail verification failed!");
                    System.out.println("Account was not created.");

                    registeredName = "";
                    registeredEmail = "";
                    registeredPassword = "";
                }
            }

            else if (choice == 2) {

                if (!accountCreated) {

                    System.out.println("\nPlease create an account first.");

                } else if (loggedIn) {

                    System.out.println("\nYou are already logged in.");

                } else {

                    System.out.println("\n----- LOGIN -----");

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    if (email.equals(registeredEmail) &&
                        password.equals(registeredPassword)) {

                        loggedIn = true;

                        System.out.println("\nLogin Successfully!");
                        System.out.println("Welcome, " + registeredName + "!");

                    } else {

                        System.out.println("\nInvalid Email or Password!");
                    }
                }
            }

            else if (choice == 3) {

                if (loggedIn) {

                    loggedIn = false;

                    System.out.println("\nLogout Successfully!");

                } else {

                    System.out.println("\nYou are not logged in.");
                }
            }

            else if (choice == 4) {

                System.out.println("\nThank you for using sudhanmart!");
                break;

            } else {

                System.out.println("\nInvalid choice!");
            }
        }

        sc.close();