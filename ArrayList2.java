import java.util.*;

public class ArrayList2 {
    public static void main(String[] arg) {
        List<String> arr = new ArrayList<>();
        arr.add("a");
        arr.add("B");
        arr.add("vikas");
        arr.add("Promod");

        for (int i = 0; i < arr.size(); i++) {
            System.out.println(arr.get(i));
        }
    }
}
