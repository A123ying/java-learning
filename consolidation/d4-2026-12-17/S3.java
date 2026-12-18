import java.util.HashSet;

public class S3 {
    public static void main(String[] args) {
        HashSet<String> list = new HashSet<>();
        list.add("苹果");
        list.add("菠萝");
        list.add("苹果");
        list.add("香蕉");
        list.add("梨");
        System.out.println(list);
        System.out.println(list.size());
    }
}
