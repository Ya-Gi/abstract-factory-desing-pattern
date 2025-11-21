// Factory Producer
class FactoryProducer {
    public static FoodFactory getFactory(String type) {
        if (type.equalsIgnoreCase("italian")) {
            return new ItalianFactory();
        } else if (type.equalsIgnoreCase("american")) {
            return new AmericanFactory();
        }
        throw new IllegalArgumentException("Unknown factory type");
    }
}