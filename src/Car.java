public class Car {
    String model;
    String color;
    String brand;
    int year;
    int stock;
    double cost;

    public Car(String model, String color, String brand, int year, int stock, double cost) {
        this.model = model;
        this.color = color;
        this.brand = brand;
        this.year = year;
        this.stock = stock;
        this.cost = cost;
    }

    public void addOne() {
        stock++;
    }

    public void sellOne() {
        if (stock > 0) stock--;
    }

    public double getCost() {
        return cost;
    }

    public String info() {
        return brand + " " + model + " (" + year + "), цвет: " + color +
                ", в наличии: " + stock + ", цена: " + cost;
    }
}