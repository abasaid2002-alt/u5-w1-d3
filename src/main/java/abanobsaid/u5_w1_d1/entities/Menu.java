package abanobsaid.u5_w1_d1.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Menu {
    private List<Pizza> pizzaList;
    private List<Drink> drinkList;
    private List<Topping> toppingList;

    public String stampaMenu() {
        StringBuilder sb = new StringBuilder();

        sb.append("******* MENU *******\n");
        sb.append("PIZZAS\n");
        this.pizzaList.forEach(pizza -> sb.append(pizza).append("\n"));

        sb.append("\nTOPPINGS\n");
        this.toppingList.forEach(topping -> sb.append(topping).append("\n"));

        sb.append("\nDRINKS\n");
        this.drinkList.forEach(drink -> sb.append(drink).append("\n"));

        return sb.toString();
    }
}