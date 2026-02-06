package LABtASK;
import java.util.Scanner;
public class TAsk4 {



        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter number of students: ");
            int n = sc.nextInt();

            int passCount = 0, failCount = 0;
            double passSum = 0, failSum = 0;

            for (int i = 1; i <= n; i++) {
                System.out.print("Enter marks of student " + i + ": ");
                int marks = sc.nextInt();

                if (marks >= 60) {
                    passCount++;
                    passSum += marks;
                } else {
                    failCount++;
                    failSum += marks;
                }
            }

            double passAvg = (passCount > 0) ? passSum / passCount : 0;
            double failAvg = (failCount > 0) ? failSum / failCount : 0;

            System.out.println("Passed students: " + passCount);
            System.out.println("Failed students: " + failCount);
            System.out.println("Average of passed students: " + passAvg);
            System.out.println("Average of failed students: " + failAvg);
        }
    }


