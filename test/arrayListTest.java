import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class arrayListTest {

    @Test
    public void testThatWhenAListIsFirstCreated_ItIsEmpty() {
        ArrayList list = new ArrayList();
        assertEquals(true, list.IsEmpty());
    }

    @Test
    public void testThatWhenAnElementIsAddedToAList_ItIsNotEmpty() {
        ArrayList list = new ArrayList();
        list.Add(100);

        boolean expected = false;
        boolean actual = list.IsEmpty();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenAListIsCreated_AnElementCanBeAddedToTheList() {
        ArrayList list = new ArrayList();
        list.Add(10);
        list.Add(20);
        assertEquals(20, list.Get(1));
    }

    @Test
    public void testThatWhenAnElementIsAddedToAList_TheElementsCanBeGottenByTheIndex() {
        ArrayList list = new ArrayList();
        list.Add(5);
        list.Add(15);
        assertEquals(15, list.Get(1));
    }

    @Test
    public void testThatWhenAnElementIsAddedToAList_TheSizeIncreases() {
        ArrayList list = new ArrayList();
        list.Add(1);
        list.Add(2);
        assertEquals(2, list.Size());
    }

    @Test
     public void testThatWhenAnElementIsAdded_ItCanBeRemovedByAGivenIndex() {
        ArrayList list = new ArrayList();
        list.Add(10);
        list.Add(20);
        list.Add(30);
        list.Remove(2);

        int expected = 20;
        int actual = list.Get(1);
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenTwoElementAreAddedToAList_OneIsRemoved_ItIsNotEmpty(){
        ArrayList list = new ArrayList();
        list.Add(10);
        list.Add(20);
        list.Remove(1);

        boolean expected = false;
        boolean actual = list.IsEmpty();
        assertEquals(expected, actual);
    }
}
