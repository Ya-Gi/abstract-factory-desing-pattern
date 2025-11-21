class AmericanFactory implements FoodFactory {
    public Pizza createPizza() {
        return new PepperoniPizza();
    }
    public Drink createDrink() {
        return new Juice();
    }
}