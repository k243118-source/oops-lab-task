package LABtASK;
import java.util.Scanner;
public class TASK1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

                String item;
                double price;
                double subtotal = 0;
                char choice = 'y';

                while (choice == 'y' || choice == 'Y') {
                    System.out.print("Enter item name: ");
                    sc.nextLine();           // clear buffer
                    item = sc.nextLine();

                    System.out.print("Enter price: ");
                    price = sc.nextDouble();

                    subtotal += price;

                    System.out.print("Continue (y/n): ");
                    choice = sc.next().charAt(0);
                }

                double discountPercent = 10;
                double discountAmount = subtotal * 0.10;
                double totalBeforeTax = subtotal - discountAmount;
                double salesTax = totalBeforeTax * 0.05;
                double invoiceTotal = totalBeforeTax + salesTax;

                System.out.println("\nSubtotal: $" + subtotal);
                System.out.println("Discount percent: " + discountPercent);
                System.out.println("Discount amount: $" + discountAmount);
                System.out.println("Total before tax: $" + totalBeforeTax);
                System.out.println("Sales tax: 5%");
                System.out.println("Invoice total: $" + invoiceTotal);
            }
        }

