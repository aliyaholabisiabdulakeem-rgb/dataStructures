public class Queue {
    int[] items = new int[10];
    int count = 0;

    public void Enqueue(int number) {
        items[count] = number;
        count = count + 1;
    }

    public int Dequeue() {
        int firstNumber = items[0];

        for (int index = 0; index < count - 1; index++) {
            items[index] = items[index + 1];
        }
        count = count --;
        return firstNumber;
    }

    public int Peek() {
        return items[0];
    }

    public int Size() {
        return count;
    }

    public boolean IsEmpty() {
        return count == 0;
    }
}