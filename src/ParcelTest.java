import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
public class ParcelTest {
    @Test
    public void shouldBeOneHundredTimesTwoWhenStandardParcel() {
        StandardParcel standardParcel = new StandardParcel("lorem ipsum", 100, "addy", 12);
        int calc = standardParcel.calculateDeliveryCost();
        Assertions.assertEquals(calc, 200);
    }
    @Test
    public void shouldBeOneHundredTimesFourWhenFragileParcel() {
        FragileParcel fragileParcel = new FragileParcel("lorem ipsum", 100, "addy", 12);
        int calc = fragileParcel.calculateDeliveryCost();
        Assertions.assertEquals(calc, 400);
    }
    @Test
    public void shouldBeOneHundredTimesThreeWhenPerishableParcel() {
        PerishableParcel perishableParcel = new PerishableParcel("lorem ipsum", 100, "addy", 12, 12);
        int calc = perishableParcel.calculateDeliveryCost();
        Assertions.assertEquals(calc, 300);
    }

    @Test
    public void shouldBeExpiredWhenCurrentDayIsMoreThanSumOfTimeToLiveAndSendDay() {
        PerishableParcel perishableParcel = new PerishableParcel("lorem ipsum", 100, "addy", 12, 12);
        Assertions.assertTrue(perishableParcel.isExpired(25));
    }
}
