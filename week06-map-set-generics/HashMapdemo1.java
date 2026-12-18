import java.util.HashMap;

public class HashMapdemo1 {
    public static void main(String[] args) {
        HashMap<String, Integer> price = new HashMap<>();
        price.put("三体", 25);
        price.put("王朝", 45);
        price.put("java开发手册", 30);
        price.put("java开发手册2", 35);
        System.out.println(price.get("三体"));
        System.out.println(price.get("王朝"));
        price.put("三体", 50);
        System.out.println(price.get("三体"));
        System.out.println(price.size());
    }
}
