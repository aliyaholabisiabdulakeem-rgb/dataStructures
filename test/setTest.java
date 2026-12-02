import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class setTest {

    @Test
    public void testThatWhenANewSetIsCreated_ItIsEmptyAtStart() {
        Set set = new Set();

        boolean expected = true;
        boolean actual = set.IsEmpty();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenAnElementsIsAddedToASet_ItIsNotEmpty() {
        Set set = new Set();
        set.Add(100);

        boolean expected = false;
        boolean actual = set.IsEmpty();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenTwoDifferentElementsAreAddedToASet_SizeIsTwo() {
        Set set = new Set();
        set.Add(10);
        set.Add(20);

        int expected = 2;
        int actual = set.Size();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenTwoDuplicateNumbersAreAddedTwice_ItReturnsOne() {
        Set set = new Set();
        set.Add(10);
        set.Add(10);

        int expected = 1;
        int actual = set.Size();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenAnElementInASetIsContainedInASet_ItReturnsTrue() {
        Set set = new Set();
        set.Add(10);
        set.Add(20);

        boolean expected = true;
        boolean actual = set.Contains(20);
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenAnElementInASetIsNotContainedInASet_ItReturnsFalse() {
        Set set = new Set();
        set.Add(10);

        boolean expected = false;
        boolean actual = set.Contains(99);
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenThreeElementsAreAddedToASet_SizeIsThree() {
        Set set = new Set();
        set.Add(1);
        set.Add(2);
        set.Add(3);

        int expected = 3;
        int actual = set.Size();
        assertEquals(expected, actual);
    }
}