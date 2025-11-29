class CarPark {
    private int carID;
    private int chargePerHour;
    private float parkedTime;

    void setData(int id, int charge, float time) {
        carID = id;
        chargePerHour = charge;
        parkedTime = time;
    }

    void showData() {
        System.out.println("Car ID: " + carID);
        System.out.println("Parked Hours: " + parkedTime);
        System.out.println("Total Charge: " + (chargePerHour * parkedTime));
    }
}

public class CarTest {
    public static void main(String[] args) {
        CarPark car = new CarPark();
        car.setData(101, 50, 3.5f);
        car.showData();
    }
}
