void main() {
    // İtalyan teması
    FoodFactory italianFactory = FactoryProducer.getFactory("italian"); // Client sadece string veriyor
    Pizza italianPizza = italianFactory.createPizza();
    Drink italianDrink = italianFactory.createDrink();
    italianPizza.prepare();
    italianDrink.serve();

    System.out.println();

    // Amerikan teması
    FoodFactory americanFactory = FactoryProducer.getFactory("american"); // Client sadece string veriyor
    Pizza americanPizza = americanFactory.createPizza();
    Drink americanDrink = americanFactory.createDrink();
    americanPizza.prepare();
    americanDrink.serve();
}