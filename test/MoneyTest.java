import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {

    private Money m12CHF,m14CHF,expected,m14CHFb,m14EUR;

    @BeforeEach
    public void setUp() {
        m12CHF= new Money(12, "CHF");
        m14CHF= new Money(14, "CHF");
        m14CHFb= new Money(14, "CHF");
        m14EUR= new Money(14, "EUR");
        expected = new Money(26, "CHF");
    }

    @Test
    public void testAdd() throws DeviseException {
        Money result = m12CHF.add(m14CHF);
        assertEquals(expected, result);
    }

    @Test
    public void testAddExcep() {
        Exception exception = assertThrows(DeviseException.class, () -> {
            m14EUR.add(m14CHF);
        });

        String expectedMessage = "Devises différentes";
        String actualMessage = exception.toString();
        assertTrue(actualMessage.contains(expectedMessage));
    }

    @Test
    public void testEqualsObject() {
        assertEquals(m14CHF, m14CHFb);
        assertNotEquals(m14CHF, m14EUR);
    }
}