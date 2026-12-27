import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

public class ParcelBoxTest {
    @Test
    public void shouldNotAddParcelIfWeightIsMoreThanMaxWeight() {
        StandardParcel standardParcel = new StandardParcel("lorem ipsum", 41, "addy", 12);
        ParcelBox<StandardParcel> testBox = new ParcelBox<>(40);
        testBox.addParcel(standardParcel);
        ArrayList<StandardParcel> list = testBox.getAllParcels();
        Assertions.assertFalse(list.contains(standardParcel));
    }
    @Test
    public void shouldAddParcelIfWeightIsLessThanMaxWeight() {
        StandardParcel standardParcel = new StandardParcel("lorem ipsum", 39, "addy", 12);
        ParcelBox<StandardParcel> testBox = new ParcelBox<>(40);
        testBox.addParcel(standardParcel);
        ArrayList<StandardParcel> list = testBox.getAllParcels();
        Assertions.assertTrue(list.contains(standardParcel));
    }
    @Test
    public void shouldAddParcelIfWeightEqualsMaxWeight() {
        StandardParcel standardParcel = new StandardParcel("lorem ipsum", 40, "addy", 12);
        ParcelBox<StandardParcel> testBox = new ParcelBox<>(40);
        testBox.addParcel(standardParcel);
        ArrayList<StandardParcel> list = testBox.getAllParcels();
        Assertions.assertTrue(list.contains(standardParcel));
    }
}
