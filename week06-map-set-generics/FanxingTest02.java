public class FanxingTest02 {
    public static void main(String[] args) {
        Fanxing01<String> book = new Fanxing01<>();
        book.setValue("aaa");
        book.setValue("bbb");
        System.out.println(book.getValue());
        Fanxing01<Integer> count = new Fanxing01<>();
        count.setValue(6665);
        System.out.println(count.getValue());
    }
}
