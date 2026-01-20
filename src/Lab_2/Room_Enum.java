package Lab_2;
import java.util.*;

enum RoomType {
    Standard(6000),
    Deluxe(8000),
    Suite(9000);

    private int days;
    private double baseTariff;

    RoomType(double baseTariff) {
        this.baseTariff = baseTariff;
    }

    double calcCost(int days) {
        return days * baseTariff;
    }

    double calcTariff() {
        return baseTariff;
    }
}

public class Room_Enum {
    public static void main(String[] args) {
        RoomType r1 = RoomType.Standard;
        RoomType r2 = RoomType.Suite;
        System.out.println(r1.calcTariff());
        System.out.println(r1.calcCost(6));
        System.out.println(r2.calcCost(6));
    }
}
