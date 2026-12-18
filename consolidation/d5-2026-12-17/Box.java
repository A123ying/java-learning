import java.util.ArrayList;

public class Box<T> {
    public static void main(String[] args) {
        Box<String> box1 = new Box<>();
        box1.setName("aad时代大厦");
        System.out.println(box1 + "  " + box1.getName());
        Box<Integer> box2 = new Box<>();
        box2.setName(66554);
        System.out.println(box2 + "  " + box2.getName());
        ArrayList<String> list = new ArrayList<>();
        list.add("dada6");
        list.add("dada1");
        list.add("dada2");
        Box.printFirst(list);
    }

    private T name;

    public T getName() {
        return name;
    }

    public void setName(T name) {
        this.name = name;
    }

    public static <T> void printFirst(ArrayList<T> list) {
        System.out.println(list.get(0));
    }
}
