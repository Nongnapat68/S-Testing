import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class mainTest {

    @Test
    public void Testing01() {
        main obj = new main();
        assertEquals(2, obj.calculateBloodPressure(150,100));
    }

}