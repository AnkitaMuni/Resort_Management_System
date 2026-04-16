package ResortManagement.model;

public class Activity {
    private String name;
    private double price;

    public Activity(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}
