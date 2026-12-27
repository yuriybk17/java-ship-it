import java.util.ArrayList;

public class ParcelBox<T extends Parcel> {
        ArrayList<T> box = new ArrayList<>();
        int maxWeight;
        public ParcelBox(int maxWeight) {
            this.maxWeight = maxWeight;
        }
        public void addParcel(T parcel) {
            if (parcel.getWeight() > maxWeight) {
                System.out.println("Вес посылки слишком большой. Её невозможно добавить в эту коробку.");
            } else {
                box.add(parcel);
            }
        }
        public void getAllParcels() {
            for(T parcel : box) {
                System.out.println(parcel);
            }
        }
}