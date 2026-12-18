import java.util.HashMap;

public class S2 {
    public static void main(String[] args) {
        String s = " java python java go python java";
        String[] newS = s.trim().split(" ");
        HashMap<String, Integer> count = new HashMap<>();
        for (String re : newS) {
            if (count.containsKey(re)) {
                count.put(re, count.get(re) + 1);
            } else {
                count.put(re, 1);
            }
        }
        for (String m : count.keySet()) {
            System.out.println(m + " :" + count.get(m));
        }
    }
}
