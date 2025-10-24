import java.time.Year;

public class Main {
    public static void main(String[] args) {
        // Создаем массив машин для тестирования
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Black", 25000.0, "AB1234CD"),
            new Car(2, "BMW", "X5", 2019, "White", 45000.0, "EF5678GH"),
            new Car(3, "Toyota", "Corolla", 2018, "Red", 20000.0, "IJ9012KL"),
            new Car(4, "Mercedes", "C-Class", 2021, "Blue", 42000.0, "MN3456OP"),
            new Car(5, "Toyota", "RAV4", 2015, "Silver", 18000.0, "QR7890ST")
        };

        // Тестируем метод getCarByBrend
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Toyota cars found: " + toyotaCars.length);

        // Тестируем метод getCarByBrendAndYearOperational
        Car[] oldToyotaCars = getCarByBrendAndYearOperational(cars, "Toyota", 3);
        System.out.println("Toyota cars older than 3 years: " + oldToyotaCars.length);
        for (Car car : oldToyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel() + " (" + car.getYear() + ")");
        }
    }

    public static Car[] getCarByBrend(Car[] cars, String brend) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                count++;
            }
        }

        Car[] result = new Car[count];
        int index = 0;

        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                result[index++] = car;
            }
        }

        return result;
    }

    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
        int currentYear = Year.now().getValue();
        int count = 0;

        // Считаем количество машин, удовлетворяющих условиям
        for (Car car : cars) {
            int carAge = currentYear - car.getYear();
            if (car.getBrand().equalsIgnoreCase(brend) && carAge > years) {
                count++;
            }
        }

        // Создаем и заполняем результирующий массив
        Car[] result = new Car[count];
        int index = 0;

        for (Car car : cars) {
            int carAge = currentYear - car.getYear();
            if (car.getBrand().equalsIgnoreCase(brend) && carAge > years) {
                result[index++] = car;
            }
        }

        return result;
    }
}
