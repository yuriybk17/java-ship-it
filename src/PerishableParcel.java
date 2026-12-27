public class PerishableParcel extends Parcel {
    private int timeToLive;

    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay, 3);
        this.timeToLive = timeToLive;
    }

    public boolean isExpired(int currentDay) {
        int sendDay = getSendDay();
        //исправил сравнение на строгое
        return  sendDay + timeToLive < currentDay;
    }

    @Override
    public String toString() {
        return super.toString() + ", timeToLive=" + timeToLive +
                '}';
    }
}
