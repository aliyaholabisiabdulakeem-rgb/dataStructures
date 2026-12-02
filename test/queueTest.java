import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class queueTest {

    @Test
    public void testThatWhenAQueueIsCreated_ItIsEmpty() {
        Queue queue = new Queue();

        boolean expected = true;
        boolean actual = queue.IsEmpty();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenAnElementIsAddedToAQueue_ItIsNotEmpty() {
        Queue queue = new Queue();
        queue.Enqueue(10);

        boolean expected = false;
        boolean actual = queue.IsEmpty();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenAnElementIsAddedToAQueue_TheSizeIncreses() {
        Queue queue = new Queue();
        queue.Enqueue(10);
        queue.Enqueue(20);

        int expected = 2;
        int actual = queue.Size();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenAnElementIsRemovedFromAQueue_SizeDecreases() {
        Queue queue = new Queue();
        queue.Enqueue(10);
        queue.Enqueue(20);
        queue.Enqueue(30);

        int expectedFirst = 10;
        int actualFirst = queue.Dequeue();
        assertEquals(expectedFirst, actualFirst);

        int expectedSize = 3;
        int actualSize = queue.Size();
        assertEquals(expectedSize, actualSize);
    }

    @Test
    public void testThatWhenAnElementIsRemovedFromAQueue_TheFirstElementWillBeRemovedFirst() {
        Queue queue = new Queue();
        queue.Enqueue(10);
        queue.Enqueue(20);

        assertEquals(10, queue.Dequeue());
        assertEquals(20, queue.Dequeue());
    }

    @Test
    public void testThatWhenAQueueIsPeekedThrough_ItReturnsTheFirstElement() {
        Queue queue = new Queue();
        queue.Enqueue(10);
        queue.Enqueue(20);

        int expected = 10;
        int actual = queue.Peek();
        assertEquals(expected, actual);
        assertEquals(2, queue.Size());
    }
}