package LABtASK;
import java.util.Scanner;
public class Task5 {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter username: ");
            String name = sc.nextLine();

            System.out.print("Enter password: ");
            int password = sc.nextInt();

            System.out.print("Confirm password: ");
            int confirm = sc.nextInt();

            int balance = 10000;
            char choice = 'y';

            if (password == confirm) {
                System.out.println("Login Successful!");

                while (choice == 'y' || choice == 'Y') {
                    System.out.println("\n** Welcome to Bank of Pakistan **");
                    System.out.println("1. Deposit Money");
                    System.out.println("2. Withdraw Amount");
                    System.out.println("3. Account Status");
                    System.out.print("Select your choice: ");
                    int select = sc.nextInt();

                    if (select == 1) {
                        System.out.print("Enter deposit amount: ");
                        int deposit = sc.nextInt();
                        balance += deposit;
                    }
                    else if (select == 2) {
                        System.out.print("Enter withdraw amount: ");
                        int withdraw = sc.nextInt();
                        balance -= withdraw;
                    }
                    else if (select == 3) {
                        System.out.println("Username: " + name);
                        System.out.println("Current Balance: " + balance);
                    }
                    else {
                        System.out.println("Invalid choice!");
                    }

                    System.out.print("Do you want to continue? (y/n): ");
                    choice = sc.next().charAt(0);
                }
            } else {
                System.out.println("Password mismatch!");
            }
        }
    }


