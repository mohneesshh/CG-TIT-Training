import java.util.*;

public class LoanApprove {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter credit score: ");
        int creditScore = sc.nextInt();

        System.out.println("enter income: ");
        int income = sc.nextInt();

        System.out.println("enter debt to income ratio: ");
        double debtToIncomeRatio = sc.nextDouble();

        if (creditScore < 600)
            System.out.println("Loan Decision: Rejected");
        else if (creditScore >= 750 && debtToIncomeRatio <= 40) {
            System.out.println("Loan Decision: Approved (Prime 9.0%)");
        } else if (creditScore >= 600 && creditScore <= 749 && debtToIncomeRatio <= 35 && income >= 400000) {
            System.out.println("Loan Decision: Approved (Standard 11.5%)");
        } else
            System.out.println("Loan Decision: Manual Review");

        sc.close();
    }

}
