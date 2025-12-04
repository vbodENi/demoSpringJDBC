package fr.eni.demoSpringJDBC.dal;

import fr.eni.demoSpringJDBC.bo.Pizza;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class PizzaRepositoryImplTest {

    @Autowired
    private PizzaRepository pizzaRepository;

    @Test
    @DisplayName("test findAllPizzas cas plusieurs pizzas existent")
    public void testFindAllPizzaCasPlusieursPizza()
    {
        //AAA
        //Arrange : Préparation du test

        //Act : Appel de la méthode à tester
        List<Pizza> pizzas = pizzaRepository.findAllPizza();

        //Assert : Vérification du résultat du act
        assertNotNull(pizzas);
        assertEquals(3,pizzas.size());
    }

    @Test
    @DisplayName("test findPizzaById cas id existe")
    public void testFindPizzaById()
    {
        //AAA
        //Arrange : Préparation du test
        int id = 2;
        //Act : Appel de la méthode à tester
        Pizza pizza = pizzaRepository.findPizzaById(2);

        //Assert : Vérification du résultat du act
        assertNotNull(pizza);
        assertEquals(id,pizza.getId());
        assertEquals("DELLA NONAaaaa",pizza.getNom());
    }
}
