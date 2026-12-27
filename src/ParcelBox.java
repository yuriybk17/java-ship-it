import java.util.ArrayList;

public class ParcelBox<T extends Parcel> {
        private ArrayList<T> box = new ArrayList<>();
        private int maxWeight;
        public ParcelBox(int maxWeight) {
            this.maxWeight = maxWeight;
        }
        // Сделал так чтобы метод возвращал true либо false в зависимости от успешности добавления посылки в коробку
        public boolean addParcel(T parcel) {
            int currentWeight = 0;
            for(T boxedParcel : box) {
                currentWeight += boxedParcel.getWeight();
            }
            //Исправил проверку веса
            if ((parcel.getWeight() + currentWeight) > maxWeight) {
                System.out.println("Вес посылки слишком большой. Её невозможно добавить в эту коробку.");
                return false;
            } else {
                box.add(parcel);
                return true;
            }
        }
        //сделал так, чтобы метод возвращал копию
        public ArrayList<T> getAllParcels() {
            ArrayList<T> allParcels = new ArrayList<>();
            allParcels.addAll(box);
            return allParcels;
        }
}