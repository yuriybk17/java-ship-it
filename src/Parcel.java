public abstract class Parcel {
    private String description;
    private int weight;
    private String deliveryAddress;
    private int sendDay;
     final int defaultPrice;

    public Parcel(String description, int weight, String deliveryAddress, int sendDay, int defaultPrice) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
        this.defaultPrice = defaultPrice;
    }

    public void packageItem() {
        System.out.println("Посылка " + getDescription() + " упакована");
    }

    public void deliver() {
        System.out.println("Посылка " + getDescription() + " доставлена по адресу " + getDeliveryAddress());
    }
    public int calculateDeliveryCost() {
        return defaultPrice * weight;
    }
    public String getDescription() {
        return description;
    }
    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public int getSendDay() {
        return sendDay;
    }
    public int getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "Parcel{" +
                "sendDay=" + sendDay +
                ", deliveryAddress='" + deliveryAddress + '\'' +
                ", weight=" + weight +
                ", description='" + description + '\'' +
                '}';
    }
}
