
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();

        map.add("bababa", "bebebe");
        map.add("Disco", "Elysium");

        System.out.println(map.size());
        System.out.println(map);

        System.out.println(map.get("Disco"));
        System.out.println(map.get("bababa"));

        map.remove("bababa");

        System.out.println(map);
        System.out.println(map.size());
        System.out.println(map.get("bababa"));
        System.out.println(map.get("Disco"));

        map.add("smth", "here");
        map.add("smth1", "here");
        map.add("smth2", "here");
        map.add("smth3", "here");
        map.add("smth4", "here");
        map.add("smth5", "here");
        map.add("smth6", "here");
        map.add("smth7", "here");
        map.add("smth8", "here");

        System.out.println(map);
    }

}
