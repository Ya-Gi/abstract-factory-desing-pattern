// Concrete Factory
class ItalianFactory implements FoodFactory {
    public Pizza createPizza() { return new CheesePizza(); }
    public Drink createDrink() { return new Cola(); }
}