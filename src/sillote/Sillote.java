package sillote;
import java.util.Scanner;

public class Sillote {

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       
       
       System.out.print("Enter price kilogram of rice:");
       double pricePerKg=scanner.nextDouble();
       
       
       System.out.print("Enter weight purchased(kg):");
       double weightPurchased = scanner.nextDouble();
       
       
       double totalCost = pricePerKg * weightPurchased ;
       
       
       System.out.printf("Total cost :%.2f%n",totalCost);
       
       scanner.close();
       
    }
    
}
