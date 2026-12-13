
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
    }

}
