package Lab_3;
import java.sql.SQLOutput;
import java.util.*;

class HotelServiceTask extends Thread {
    String serviceName;
    int roomNo;
    public HotelServiceTask(String serviceName,int roomNo) {
        this.serviceName = serviceName;
        this.roomNo = roomNo;
    }
    public void run() {
        try {
            System.out.println(serviceName + " starting\n");
            Thread.sleep((int)(Math.random() + 3000));
            System.out.println(serviceName + " finished\n");
        } catch(InterruptedException e) {
            System.out.println(serviceName + " interrupted\n");
        }
    }
}

public class Question_1 {
    public static void main(String[] args) {
        Thread cleaning = new Thread(new HotelServiceTask("Cleaning", 100));
        Thread food = new Thread(new HotelServiceTask("Food Delivery", 102));
        Thread maintenance = new Thread(new HotelServiceTask("Maintenance", 103));

        cleaning.start();
        food.start();
        maintenance.start();
    }
}
