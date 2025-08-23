import java.util.HashMap;
import java.util.Map;

public class HasMapList {
    public static void main(String[] arg) {
        Map<String, Integer> arrMap = new HashMap<>();

        arrMap.put("vikas", 100);
        arrMap.put("vinay", 200);
        arrMap.put("akash", 3);
        arrMap.put("akash1", 33);
        arrMap.put("akash2", 32);
        arrMap.put("akash3", 34);
        arrMap.put("akash4", 3);
        arrMap.put("akash5", 3);
        arrMap.put("akash", 3);
        arrMap.put("akash", 3);

        for (Map.Entry<String, Integer> entry : arrMap.entrySet()) {

            System.out.println(entry.getKey() + "" + entry.getValue());
        }
    }
}