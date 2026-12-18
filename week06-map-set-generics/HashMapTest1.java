import java.util.HashMap;

public class HashMapTest1 {
    public static void main(String[] args) {
        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("张三", 111);
        scores.put("jack", 121);
        scores.put("john", 91);
        scores.put("lisi", 71);
        System.out.println(scores);
        System.out.println(scores.get("jack"));
        scores.put("jack", 131);
        System.out.println(scores.get("jack"));
        System.out.println(scores);
        System.out.println(scores.keySet());
        System.out.println();
        for (String s : scores.keySet()) {
            System.out.println(s + "：" + scores.get(s));
        }
    }
}
