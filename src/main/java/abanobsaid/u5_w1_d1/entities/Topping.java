package abanobsaid.u5_w1_d1.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Topping extends Item {
    private String name;

    public Topping(String name, int calories, double price) {
        super(calories, price);
        this.name = name;
    }

    @Override
    public String toString() {
        return "Topping{" +
                "name='" + name + '\'' +
                ", calories=" + calories +
                ", price=" + String.format("%.2f", price) +
                '}';
    }
}