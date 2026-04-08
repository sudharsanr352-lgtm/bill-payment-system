import org.example.BillPayment;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    BillPayment bp = new BillPayment();

    @Test
    void testSuccess() {
        assertEquals(500, bp.payBill(500, 1000));
    }

    @Test
    void testInsufficientBalance() {
        assertThrows(IllegalArgumentException.class, () -> {
            bp.payBill(1000, 500);
        });
    }

    @Test
    void testInvalidAmount() {
        assertThrows(IllegalArgumentException.class, () -> {
            bp.payBill(-10, 500);
        });
    }
}