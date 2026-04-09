package abanobsaid.u5_w1_d1;

import abanobsaid.u5_w1_d1.entities.Drink;
import abanobsaid.u5_w1_d1.entities.Menu;
import abanobsaid.u5_w1_d1.entities.Order;
import abanobsaid.u5_w1_d1.entities.Pizza;
import abanobsaid.u5_w1_d1.entities.Table;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ActiveProfiles("test")
@SpringBootTest
class U5W1D1ApplicationTests {

	private static AnnotationConfigApplicationContext ctx;

	@BeforeAll
	static void startUp() {
		ctx = new AnnotationConfigApplicationContext(U5W1D1Application.class);
	}

	@Test
	void testPrezzoWater() {
		Drink water = ctx.getBean("water", Drink.class);
		assertEquals(1.29, water.getPrice(), 0.01);
	}

	@Test
	void testNumeroPizzeNelMenu() {
		Menu menu = ctx.getBean("menu", Menu.class);
		assertEquals(4, menu.getPizzaList().size());
	}

	@Test
	void testCostoCopertoTavolo1() {
		Table tavolo1 = ctx.getBean("table1", Table.class);
		assertEquals(2.00, tavolo1.getCostoCoperto(), 0.01);
	}

	@Test
	void testTotaleOrdine() {
		Menu menu = ctx.getBean("menu", Menu.class);
		Table tavolo1 = ctx.getBean("table1", Table.class);

		Order ordine = new Order(1, 4, tavolo1);
		menu.getPizzaList().forEach(ordine::addItem);

		assertEquals(32.318, ordine.getTotale(), 0.001);
	}

	@ParameterizedTest
	@CsvSource({
			"pizza_margherita, 1104",
			"hawaiian_pizza, 1163",
			"salami_pizza_xl, 1249"
	})
	void testCaloriePizzeParametrico(String nomePizza, int calorieAttese) {
		Pizza pizza = ctx.getBean(nomePizza, Pizza.class);
		assertEquals(calorieAttese, pizza.getCalories());
	}
}