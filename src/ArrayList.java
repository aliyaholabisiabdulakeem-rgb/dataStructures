public class ArrayList {
    int[] items = new int[3];
    int count = 0;

    public void Add(int number) {
        items[count] = number;
        count ++;
    }

    public int Get(int index) {
        return items[index];
    }

    public int Size() {
        return count;
    }

    public boolean IsEmpty() {
        return count == 0;
    }

    public void Remove(int index){
        for(int i = index; i < count - 1; i++){
            items[i] = items[i + 1];
        }
        count --;
    }
}