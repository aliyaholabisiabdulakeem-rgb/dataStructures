import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class mapTest {

    private map map;
    private String name1 = "Aliyah";
    private String name2 = "Musa";
    private String name3 = "John";

    @BeforeEach
    public void setUp() {
        map = new map();
        map.put(name1, "90");
        map.put(name2, "50");
    }

    @Test
    public void testThatMapIsEmptyAtStart() {
        map emptyMap = new map();
        assertTrue(emptyMap.isEmpty());
        assertEquals(0, emptyMap.size());
    }

    @Test
    public void testThatMapCanStoreAndRetrieveValue() {
        assertEquals("90", map.get(name1));
        assertEquals("50", map.get(name2));
    }

    @Test
    public void testThatMapCanUpdateExistingValue() {
        map.put(name1, "100");
        assertEquals("100", map.get(name1));
        assertEquals(2, map.size());
    }

    @Test
    public void testThatMapCanStoreManyValues() {
        map.put(name3, "70");
        assertEquals(3, map.size());
        assertEquals("70", map.get(name3));
    }

    @Test
    public void testThatMapCanRemoveValue() {
        map.remove(name1);
        assertFalse(map.containsKey(name1));
        assertTrue(map.containsKey(name2));
        assertEquals(1, map.size());
    }

    @Test
    public void testThatMapReturnsNullForMissingKey() {
        assertNull(map.get("Nobody"));
    }

    @Test
    public void testThatMapCanCheckIfKeyExists() {
        assertTrue(map.containsKey(name2));
        assertFalse(map.containsKey(name3));
    }
}