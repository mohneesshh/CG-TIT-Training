import java.util.*; 
public class IncomeTax{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("enter Income:");
        double income = sc.nextDouble();

        double baseTax = 0.0;

        if (income >1200000) {
            baseTax +=(income- 1200000)* 0.15;
            baseTax+= (1200000-700000) *0.10;
            baseTax +=(700000 -300000)* 0.05;
        }else if (income > 700000) {
            baseTax +=(income - 700000) *0.10;
            baseTax += (700000- 300000)* 0.05;
        }else if(income >300000){
            baseTax +=(income - 300000)* 0.05;
        }

        double cess=baseTax*0.04;
        double totalTax= baseTax +cess;

        double netTakeHome =income- totalTax;

        System.out.println("base tax:"+ String.format("%.2f", baseTax));

        System.out.println("Cess:" + String.format("%.2f", cess));
        System.out.println("Total Tax:" + String.format("%.2f", totalTax));

        System.out.println("Net Take-Home= " + String.format("%.2f", netTakeHome));


        sc.close();
    }
}