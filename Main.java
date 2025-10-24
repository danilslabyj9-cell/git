public class Main {
    public static void main(String[] args) {
        // Создаем массив машин для тестирования
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Black", 25000.0, "AB1234CD"),
            new Car(2, "BMW", "X5", 2019, "White", 45000.0, "EF5678GH"),
            new Car(3, "Toyota", "Corolla", 2018, "Red", 20000.0, "IJ9012KL"),
            new Car(4, "Mercedes", "C-Class", 2021, "Blue", 42000.0, "MN3456OP")
        };

        // Тестируем метод getCarByBrend
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Toyota cars found: " + toyotaCars.length);
        for (Car car : toyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel());
        }
    }

    public static Car[] getCarByBrend(Car[] cars, String brend) {
        // Сначала считаем количество машин нужной марки
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                count++;
            }
        }

        // Создаем массив нужного размера
        Car[] result = new Car[count];
        int index = 0;

        // Заполняем массив
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                result[index++] = car;
            }
        }

        return result;
    }
}
