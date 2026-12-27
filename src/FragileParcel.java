public class FragileParcel extends  Parcel implements Trackable{

    public FragileParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay, 4);
    }
    public void reportStatus(String newLocation) {
        System.out.println("Посылка " + getDescription() + " изменила местоположение на " + newLocation);
    }
    @Override
    public void packageItem() {
        System.out.println("Посылка " + getDescription() + " обёрнута в защитную плёнку");
        System.out.println("Посылка " + getDescription() + " упакована");
    }
}
