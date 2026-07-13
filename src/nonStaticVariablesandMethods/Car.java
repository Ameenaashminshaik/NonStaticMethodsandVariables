package nonStaticVariablesandMethods;

public class Car {
    String carMake;
    String carModel;
    int manufacturingYear;

    public void addCarDetails(String carMake, String carModel, int manufacturingYear) {
        this.carMake = carMake;
        this.carModel = carModel;
        this.manufacturingYear = manufacturingYear;
    }

    public String displayDetails() {
        return "Make: " + carMake + ", Model: " + carModel + ", Year: " + manufacturingYear;
    }

    public static void main(String[] args) {
        Car car = new Car();
        car.addCarDetails("Toyota", "Camry", 2022);
        System.out.println(car.displayDetails());
    }
}
