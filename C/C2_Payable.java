package C;

interface Payable {

    double calculatePay();
    default void printPaySlip() {
        double amount = calculatePay();
        double tax = Payable.taxFor(amount);

        System.out.println("Gross Pay: " + amount);
        System.out.println("Tax: " + tax);
        System.out.println("Net Pay: " + (amount - tax));
    }

    static double taxFor(double amount) {
        if (amount <= 50000) {
            return amount * 0.10;
        } else {
            return (50000 * 0.10) + ((amount - 50000) * 0.20);
        }
    }
}

class FullTimeFaculty implements Payable {
    private double monthlySalary;

    public FullTimeFaculty(double monthlySalary) {
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculatePay() {
        return monthlySalary;
    }
}

class VisitingFaculty implements Payable {
    private int hours;
    private double hourlyRate;

    public VisitingFaculty(int hours, double hourlyRate) {
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculatePay() {
        return hours * hourlyRate;
    }
}

public class C2_Payable {
    public static void main(String[] args) {
        Payable[] faculty = {
            new FullTimeFaculty(60000),
            new VisitingFaculty(40, 1000)
        };

        for (int i = 0; i < faculty.length; i++) {
            System.out.println("Faculty " + (i + 1));
            faculty[i].printPaySlip();
            System.out.println();
        }
    }
}
