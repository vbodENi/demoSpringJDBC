package fr.eni.demoSpringJDBC.dal;

import fr.eni.demoSpringJDBC.bo.Pizza;

import java.util.List;

public interface PizzaRepository {

    List<Pizza> findAllPizza();

    Pizza findPizzaById(int id);
}
