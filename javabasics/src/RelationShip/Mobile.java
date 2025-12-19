package RelationShip;

public class Mobile {
    private String brand;
    private double price;
    private String color;
    private sim sim;

    public Mobile(String brand, double price, String color) {
        this.brand = brand;
        this.price = price;
        this.color = color;
    }

    // getters
    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public String getColor() {
        return color;
    }

    // setters
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void detailsofmobile() {
        System.out.println("brand name:" + brand);
        System.out.println("price of mobile:" + price);
        System.out.println("color of mobile:" + color);

        if (!isslotEmpty()) {
            sim.detailsofsim();
        }
    }

    public boolean isslotEmpty() {
        return sim == null;
    }

    public void addsim(sim sim) {
        if (isslotEmpty()) {
            this.sim = sim;
            System.out.println(sim.getCompany() + " add sim");
        } else {
            System.out.println("sim already exists");
        }
    }

    public void removesim() {
        if (!isslotEmpty()) {
            System.out.println(sim.getCompany() + " remove sim from mobile");
            sim = null;
        } else {
            System.out.println("sim slot is empty");
        }
    }
}
