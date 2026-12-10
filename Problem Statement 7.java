Problem Statement 7:
7. Electricity Bill Generator: Write a Java program to generate electricity bills for different types of customers – Domestic and Commercial. Define customer categories. Apply concept of Interfaces to calculate bills based on tariff rules. Handle exceptions for invalid unit entries. (Use concept of Interfaces and exception handling).

Code:
import java.util.Scanner;

class InvalidUnitException extends Exception {
    public InvalidUnitException(String message) {
        super(message);
    }
}

interface TariffRules {
    double calculateBill(int units) throws InvalidUnitException;
}

class DomesticCustomer implements TariffRules {
    @Override
    public double calculateBill(int units) throws InvalidUnitException {
        if (units < 0) {
            throw new InvalidUnitException("Domestic units cannot be negative.");
        }
        return units * 5.50; 
    }
}

class CommercialCustomer implements TariffRules {
    @Override
    public double calculateBill(int units) throws InvalidUnitException {
        if (units < 0) {
            throw new InvalidUnitException("Commercial units cannot be negative.");
        }
        return units * 10.50; 
    }
}

public class ElectricityBillGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TariffRules domestic = new DomesticCustomer();
        TariffRules commercial = new CommercialCustomer();

        try {
            System.out.print("Enter Domestic units consumed: ");
            int domUnits = scanner.nextInt();
            System.out.println("Domestic Bill Amount: ₹" + domestic.calculateBill(domUnits));

            System.out.print("Enter Commercial units consumed: ");
            int comUnits = scanner.nextInt();
            System.out.println("Commercial Bill Amount: ₹" + commercial.calculateBill(comUnits));

            System.out.print("Enter units to test negative value exception: ");
            int invalidUnits = scanner.nextInt();
            System.out.println("Bill Amount: ₹" + domestic.calculateBill(invalidUnits));

        } catch (InvalidUnitException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: Invalid input format. Please enter an integer.");
        } finally {
            scanner.close();
        }
    }
}
