package abanobsaid.u5_w1_d1.runners;

import abanobsaid.u5_w1_d1.entities.Drink;
import abanobsaid.u5_w1_d1.entities.Menu;
import abanobsaid.u5_w1_d1.entities.Order;
import abanobsaid.u5_w1_d1.entities.Pizza;
import abanobsaid.u5_w1_d1.entities.Table;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class OrderRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(OrderRunner.class);

    private final Menu menu;
    private final Table table1;
    private final Pizza pizzaMargherita;
    private final Pizza hawaiianPizza;
    private final Drink lemonade;
    private final Drink wine;

    public OrderRunner(
            Menu menu,
            @Qualifier("table1") Table table1,
            @Qualifier("pizza_margherita") Pizza pizzaMargherita,
            @Qualifier("hawaiian_pizza") Pizza hawaiianPizza,
            @Qualifier("lemonade") Drink lemonade,
            @Qualifier("wine") Drink wine
    ) {
        this.menu = menu;
        this.table1 = table1;
        this.pizzaMargherita = pizzaMargherita;
        this.hawaiianPizza = hawaiianPizza;
        this.lemonade = lemonade;
        this.wine = wine;
    }

    @Override
    public void run(String... args) {
        log.info("\n{}", menu.stampaMenu());

        Order ordine = new Order(1, 4, table1);
        ordine.addItem(pizzaMargherita);
        ordine.addItem(hawaiianPizza);
        ordine.addItem(lemonade);
        ordine.addItem(wine);

        log.info("\n{}", ordine.dettagliOrdine());
    }
}