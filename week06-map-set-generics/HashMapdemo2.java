import java.util.HashMap;

public class HashMapdemo2 {
    public static void main(String[] args) {
        HashMap<String, Integer> count = new HashMap<>();
        String s = "java is fun java is fast java";
        String[] s1 = s.split(" ");
        for (int i = 0; i < s1.length; i++) {
            if (i == 0) {
                System.out.print("[ " + s1[i]);
            } else if (i != s1.length - 1) {
                System.out.print(", " + s1[i]);
            } else {
                System.out.println(", " + s1[i] + " ]");
            }
        }
        System.out.println();
        for (int i = 0; i < s1.length; i++) {
            String w = s1[i];
            if (count.containsKey(w)) {
                count.put(w, count.get(w) + 1);
            } else {
                count.put(w, 1);
            }
        }
        System.out.println(count);
    }
}
