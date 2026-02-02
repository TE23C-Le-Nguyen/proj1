class Order {
    String type;
    int price;

    Order(String type, int price) {
        this.type = type;
        this.price = price;
    }

    public String toString() {
        return type + " - " + price + " kr";
    }
}
