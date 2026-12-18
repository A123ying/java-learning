import java.util.ArrayList;

public class S1 {
    public static void main(String[] args) {
        ArrayList<String> docker = new ArrayList<>();
        docker.add("苹果");
        docker.add("aad");
        docker.add("java");
        docker.add("李");
        docker.add("苹果");
        docker.add(1, "rust");
        docker.remove("苹果");
        System.out.println(docker.size());
        docker.set(2, "aaaa");
        System.out.println(docker);
        for (int i = 0; i < docker.size(); i++) {
            System.out.println(docker.get(i));
        }
    }
}
