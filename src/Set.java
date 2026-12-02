public class Set {
    int[] items = new int[10];
    int count = 0;

    public void Add(int number) {
        if (Contains(number) == false) {
            items[count] = number;
            count = count + 1;
        }
    }

    public boolean Contains(int number) {
        for (int index = 0; index < count; index++) {
            if (items[index] == number) {
                return true;
            }
        }
        return false;
    }

    public int Size() {
        return count;
    }

    public boolean IsEmpty() {
        return count == 0;
    }
}