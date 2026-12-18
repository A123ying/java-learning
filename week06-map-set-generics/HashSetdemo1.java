import java.util.HashSet;

public class HashSetdemo1 {
    public static void main(String[] args) {
        HashSet<String> food = new HashSet<>();
        food.add("苹果");
        food.add("香蕉");
        food.add("橘子");
        food.add("菠萝");
        food.add("鸡腿");
        food.add("面包");
        food.add("火腿");
        food.add("鸭肉");
        System.out.println(food);
        System.out.println(food.size());
        System.out.println(food.add("西瓜"));
        System.out.println(food.add("面包"));
        System.out.println(food.contains("西华"));
        System.out.println(food.contains("西瓜"));
    }
}
