package abanobsaid.u5_w1_d1.config;

import abanobsaid.u5_w1_d1.entities.Drink;
import abanobsaid.u5_w1_d1.entities.Menu;
import abanobsaid.u5_w1_d1.entities.Pizza;
import abanobsaid.u5_w1_d1.entities.Table;
import abanobsaid.u5_w1_d1.entities.TableState;
import abanobsaid.u5_w1_d1.entities.Topping;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import java.util.ArrayList;
import java.util.List;

@Configuration
@PropertySource("application.properties")
public class AppConfig {

    @Bean(name = "toppings_tomato")
    public Topping toppingTomatoBean() {
        return new Topping("Tomato", 0, 0);
    }

    @Bean(name = "toppings_cheese")
    public Topping toppingCheeseBean() {
        return new Topping("Cheese", 92, 0.69);
    }

    @Bean(name = "toppings_ham")
    public Topping toppingHamBean() {
        return new Topping("Ham", 35, 0.99);
    }

    @Bean(name = "toppings_pineapple")
    public Topping toppingPineappleBean() {
        return new Topping("Pineapple", 24, 0.79);
    }

    @Bean(name = "toppings_onions")
    public Topping toppingOnionsBean() {
        return new Topping("Onions", 22, 0.69);
    }

    @Bean(name = "toppings_salami")
    public Topping toppingSalamiBean() {
        return new Topping("Salami", 86, 0.99);
    }

    @Bean(name = "pizza_margherita")
    public Pizza pizzaMargheritaBean() {
        List<Topping> tList = new ArrayList<>();
        tList.add(toppingTomatoBean());
        tList.add(toppingCheeseBean());
        return new Pizza("Pizza Margherita", tList, false);
    }

    @Bean(name = "hawaiian_pizza")
    public Pizza pizzaHawaiianBean() {
        List<Topping> tList = new ArrayList<>();
        tList.add(toppingTomatoBean());
        tList.add(toppingCheeseBean());
        tList.add(toppingHamBean());
        tList.add(toppingPineappleBean());
        return new Pizza("Hawaiian Pizza", tList, false);
    }

    @Bean(name = "salami_pizza")
    public Pizza pizzaSalamiBean() {
        List<Topping> tList = new ArrayList<>();
        tList.add(toppingTomatoBean());
        tList.add(toppingCheeseBean());
        tList.add(toppingSalamiBean());
        return new Pizza("Salami Pizza", tList, false);
    }

    @Bean(name = "salami_pizza_xl")
    public Pizza pizzaSalamiXlBean() {
        List<Topping> tList = new ArrayList<>();
        tList.add(toppingTomatoBean());
        tList.add(toppingCheeseBean());
        tList.add(toppingSalamiBean());
        return new Pizza("Salami Pizza XL", tList, true);
    }

    @Bean(name = "lemonade")
    public Drink lemonadeBean() {
        return new Drink("Lemonade", 128, 1.29);
    }

    @Bean(name = "water")
    public Drink waterBean() {
        return new Drink("Water", 0, 1.29);
    }

    @Bean(name = "wine")
    public Drink wineBean() {
        return new Drink("Wine", 607, 7.49);
    }

    @Bean(name = "menu")
    public Menu menuBean() {
        List<Pizza> pizzaList = new ArrayList<>();
        List<Drink> drinkList = new ArrayList<>();
        List<Topping> toppingList = new ArrayList<>();

        pizzaList.add(pizzaMargheritaBean());
        pizzaList.add(pizzaHawaiianBean());
        pizzaList.add(pizzaSalamiBean());
        pizzaList.add(pizzaSalamiXlBean());

        drinkList.add(lemonadeBean());
        drinkList.add(waterBean());
        drinkList.add(wineBean());

        toppingList.add(toppingTomatoBean());
        toppingList.add(toppingCheeseBean());
        toppingList.add(toppingHamBean());
        toppingList.add(toppingOnionsBean());
        toppingList.add(toppingPineappleBean());
        toppingList.add(toppingSalamiBean());

        return new Menu(pizzaList, drinkList, toppingList);
    }

    @Bean(name = "table1")
    public Table table1Bean(@Value("${coperto.price}") double costoCoperto) {
        return new Table(1, 4, TableState.LIBERO, costoCoperto);
    }

    @Bean(name = "table2")
    public Table table2Bean(@Value("${coperto.price}") double costoCoperto) {
        return new Table(2, 6, TableState.LIBERO, costoCoperto);
    }

    @Bean(name = "table3")
    public Table table3Bean(@Value("${coperto.price}") double costoCoperto) {
        return new Table(3, 8, TableState.LIBERO, costoCoperto);
    }
}