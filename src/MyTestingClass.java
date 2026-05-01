import java.util.Random;

class MyTestingClass {
    private int id;
    private String name;

    public MyTestingClass(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + id;
        result = 31 * result + (name != null ? name.hashCode() : 0);
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MyTestingClass)) return false;
        MyTestingClass other = (MyTestingClass) obj;
        return id == other.id && (name != null ? name.equals(other.name) : other.name == null);
    }
}

// Main class to run the test
class Main {
    public static void main(String[] args) {
        MyHashTable<MyTestingClass, String> table = new MyHashTable<>(100);
        Random rand = new Random();

        for (int i = 0; i < 10000; i++) {
            table.put(new MyTestingClass(rand.nextInt(100000), "Name" + i), "Value" + i);
        }

        table.printBucketSizes();
    }
}