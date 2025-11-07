public class Main {
    public static void main(String[] args) {
        System.out.println("Добро пожаловать в автосалон!");

        Car car = new Car("Supra", "синий", "Toyota", 2018, 2, 45000);

        System.out.println(car.info());

        car.sellOne();

        System.out.println("Марка: " + car.brand);
        System.out.println("Цвет: " + car.color);
        System.out.println("Модель: " + car.model);
        System.out.println("Год выпуска: " + car.year);
        System.out.println("Остаток: " + car.stock);
        System.out.println("Цена: " + car.cost);

        car.brand = "Nissan";
        car.color = "серебристый";
        car.cost = 52000;

        System.out.println(car.info());

        for (int i = 1; i <= 5; i++) {
            System.out.println("Проверка системы: шаг " + i);
        }
    }
}