import java.util.*;

public class A1_LoanEMICalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = sc.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double annualRate = sc.nextDouble();

        System.out.print("Enter tenure (years): ");
        int years = sc.nextInt();

        if (!Double.isFinite(principal) || !Double.isFinite(annualRate)
                || principal <= 0 || annualRate <= 0 || years <= 0)
        {
            System.out.println("Invalid input. All values must be positive.");
            return;
        }

        double r = annualRate / (12 * 100);
        int n = years * 12;
        double power = Math.pow(1 + r, n);
        double emi = (principal * r * power) / (power - 1);
        double totalPayment = emi * n;
        double totalInterest = totalPayment - principal;

        System.out.printf("EMI: %.2f%n", emi);
        System.out.printf("Total Payment: %.2f%n", totalPayment);
        System.out.printf("Total Interest: %.2f%n", totalInterest);
    }
}
