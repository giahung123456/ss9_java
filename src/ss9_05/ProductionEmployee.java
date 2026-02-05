package ss9_05;

public class ProductionEmployee extends Employee {
    public int numOfProducts;
    public int price;

    public ProductionEmployee(String name, int numOfProducts, int price) {
        super(name);
        this.numOfProducts = numOfProducts;
        this.price = price;
    }
    public int calculateSalary(){
        return price * numOfProducts;
    }

    @Override
    public String toString() {
        return "ProductionEmployee{" +
                "numOfProducts=" + numOfProducts +
                ", price=" + price +
                ", name='" + name + '\'' +
                '}';
    }
}
