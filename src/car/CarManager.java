package car;

import java.util.*;
import java.util.stream.Collectors;

public class CarManager {
    public static void main(String[] args) {
        System.out.println("========== ЗАДАЧА №1: Массивы ==========");
        task1Arrays();

        System.out.println("\n========== ЗАДАЧА №2: Коллекции ==========");
        task2Collections();

        System.out.println("\n========== ЗАДАЧА №3: Equals/hashCode ==========");
        task3EqualsHashCode();

        System.out.println("\n========== ЗАДАЧА №4: Stream API ==========");
        task4StreamAPI();
    }


    public static void task1Arrays() {

        int[] carYears = new int[50];


        Random random = new Random();
        for (int i = 0; i < carYears.length; i++) {
            carYears[i] = 2000 + random.nextInt(26);
        }


        System.out.println("Все года выпуска:");
        System.out.println(Arrays.toString(carYears));


        System.out.println("\nМашины после 2015 года:");
        int count = 0;
        for (int year : carYears) {
            if (year > 2015) {
                System.out.print(year + " ");
                count++;
            }
        }
        System.out.println("\nВсего: " + count);


        int currentYear = 2025;
        int sumAge = 0;
        for (int year : carYears) {
            sumAge += (currentYear - year);
        }
        double averageAge = (double) sumAge / carYears.length;
        System.out.printf("Средний возраст: %.1f лет%n", averageAge);
    }


    public static void task2Collections() {

        List<String> models = new ArrayList<>();
        models.add("Toyota Camry");
        models.add("BMW X5");
        models.add("Tesla Model S");
        models.add("Toyota Camry");
        models.add("Audi A6");
        models.add("BMW X5");
        models.add("Mercedes E-Class");
        models.add("Tesla Model 3");
        models.add("Toyota Camry");

        System.out.println("Исходный список: " + models);
        System.out.println("Размер: " + models.size());


        Set<String> uniqueModels = new LinkedHashSet<>(models);
        models = new ArrayList<>(uniqueModels);
        System.out.println("\nПосле удаления дубликатов: " + models);


        for (int i = 0; i < models.size(); i++) {
            if (models.get(i).contains("Tesla")) {
                models.set(i, "ELECTRO_CAR");
            }
        }
        System.out.println("После замены Tesla: " + models);


        models.sort(Collections.reverseOrder());
        System.out.println("После обратной сортировки: " + models);


        Set<String> modelSet = new HashSet<>(models);
        System.out.println("В HashSet: " + modelSet);
    }


    public static void task3EqualsHashCode() {

        Car car1 = new Car("VIN123", "Camry", "Toyota", 2022, 15000, 25000);
        Car car2 = new Car("VIN123", "Camry", "Toyota", 2022, 15000, 25000); // дубликат VIN
        Car car3 = new Car("VIN456", "X5", "BMW", 2023, 5000, 60000);
        Car car4 = new Car("VIN789", "A6", "Audi", 2021, 30000, 45000);
        Car car5 = new Car("VIN123", "Different", "Different", 2020, 100000, 10000); // дубликат VIN


        Set<Car> carSet = new HashSet<>();
        carSet.add(car1);
        carSet.add(car2);
        carSet.add(car3);
        carSet.add(car4);
        carSet.add(car5);

        System.out.println("Размер HashSet: " + carSet.size() + " (из 5 добавленных)");
        System.out.println("\nМашины в HashSet:");
        for (Car car : carSet) {
            System.out.println(car);
        }


        System.out.println("\nequals:");
        System.out.println("car1 = car2: " + car1.equals(car2));
        System.out.println("car1 = car3: " + car1.equals(car3));


        List<Car> carList = new ArrayList<>(carSet);
        carList.add(new Car("VIN999", "Model 3", "Tesla", 2024, 100, 80000));

        System.out.println("\nДо сортировки:");
        carList.forEach(System.out::println);

        Collections.sort(carList);

        System.out.println("\nПосле сортировки (новые → старые):");
        carList.forEach(System.out::println);
    }


    public static void task4StreamAPI() {
        List<Car> cars = Arrays.asList(
                new Car("VIN001", "Camry", "Toyota", 2023, 15000, 28000.0),
                new Car("VIN002", "X5", "BMW", 2024, 5000, 65000.0),
                new Car("VIN003", "A6", "Audi", 2022, 45000, 42000.0),
                new Car("VIN004", "Model 3", "Tesla", 2024, 1000, 55000.0),
                new Car("VIN005", "C-Class", "Mercedes", 2021, 60000, 38000.0),
                new Car("VIN006", "RAV4", "Toyota", 2023, 20000, 32000.0),
                new Car("VIN007", "M5", "BMW", 2024, 3000, 90000.0),
                new Car("VIN008", "Q7", "Audi", 2023, 25000, 58000.0),
                new Car("VIN009", "Model Y", "Tesla", 2024, 500, 60000.0),
                new Car("VIN010", "E-Class", "Mercedes", 2022, 55000, 45000.0)
        );


        System.out.println("1. Машины с пробегом < 50000 км:");
        cars.stream()
                .filter(c -> c.getMileage() < 50000)
                .forEach(System.out::println);


        System.out.println("\n2-3. Топ-3 дорогих:");
        cars.stream()
                .sorted((c1, c2) -> Double.compare(c2.getPrice(), c1.getPrice()))
                .limit(3)
                .forEach(System.out::println);


        double avgMileage = cars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0);
        System.out.printf("\n4. Средний пробег: %.2f км%n", avgMileage);


        System.out.println("\n5. Группировка по производителю:");
        Map<String, List<Car>> byManufacturer = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));

        byManufacturer.forEach((manu, carList) -> {
            System.out.println(manu + ": " + carList.size() + " машин");
        });
    }
}