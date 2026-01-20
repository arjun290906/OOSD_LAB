package Lab_2;
import java.util.*;

public class Wrapper_Class {
    public static void main(String[] args) {
        int days;
        double baseTariff, serviceCharges;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of days stayed : ");
        days = sc.nextInt();
        System.out.println("Enter base tariff and service charges : ");
        baseTariff = sc.nextDouble();
        serviceCharges = sc.nextDouble();
        Integer Days = days;
        Double BaseTariff = baseTariff;
        Double ServiceCharges = serviceCharges;
        double totalCost = Days * (BaseTariff + ServiceCharges);
        System.out.println("Days  : " + Days + "\nTariff : " + BaseTariff + "\nService Charges : " + ServiceCharges
        + "\nTotal : " + totalCost);
    }
}
