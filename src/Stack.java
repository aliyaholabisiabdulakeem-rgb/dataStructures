public class Stack {
    int[] items = new int[3];
    int count = 0;

    public void Push(int number) {
        if (count < 10) {
            items[count] = number;
            count = count + 1;
        }
    }

    public int Pop() {
        if (count == 0) {
            return -1;
        }
        count = count - 1;
        int value = items[count];
        return value;
    }

    public int Peek() {
        if (count == 0) {
            return -1;
        }
        int value = items[count - 1];
        return value;
    }

    public int Size() {
        return count;
    }

    public boolean IsEmpty() {
        if(count == 0) {
            return true;
        }
        return false;
    }
}