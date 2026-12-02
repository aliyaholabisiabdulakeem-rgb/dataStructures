import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class stackTest {

    @Test
    public void testThatWhenAListIsFirstCreated_ItIsEmpty() {
        Stack stack = new Stack();
        assertEquals(true, stack.IsEmpty());
    }

    @Test
    public void testThatWhenAnElementIsAddedToAList_ItIsNotEmpty() {
        Stack stack = new Stack();
        stack.Push(100);

        boolean expected = false;
        boolean actual = stack.IsEmpty();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenTwoElementsArePushed_ItReturnTheLastNumberWhenPeeked() {
        Stack stack = new Stack();
        stack.Push(10);
        stack.Push(20);

        int expected = 20;
        int actual = stack.Peek();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenTwoElementsInAreAddedToAStack_ThenOneIsPopped_ItReturnsTheFirstElement() {
        Stack stack = new Stack();
        stack.Push(10);
        stack.Push(20);

        int poppedValue = stack.Pop();
        assertEquals(20, poppedValue);

        int expectedTop = 10;
        int actualTop = stack.Peek();
        assertEquals(expectedTop, actualTop);
    }

    @Test
    public void testThatPeekReturnsTopElementWithoutRemovingIt() {
        Stack stack = new Stack();
        stack.Push(5);
        stack.Push(15);

        int expected = 15;
        int actual = stack.Peek();
        assertEquals(expected, actual);

        int expectedSize = 2;
        int actualSize = stack.Size();
        assertEquals(expectedSize, actualSize);
    }

    @Test
    public void testThatPushAfterPopMakesNewElementTheTop() {
        Stack stack = new Stack();
        stack.Push(1);
        stack.Push(2);
        stack.Pop();

        stack.Push(3);

        int expected = 3;
        int actual = stack.Peek();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenPopIsUsedOnEmptyStackItReturnsMinusOne() {
        Stack stack = new Stack();

        int expected = -1;
        int actual = stack.Pop();
        assertEquals(expected, actual);
    }

    @Test
    public void testThatWhenPeekIsUsedOnEmptyStackItReturnsMinusOne() {
        Stack stack = new Stack();

        int expected = -1;
        int actual = stack.Peek();
        assertEquals(expected, actual);
    }
}