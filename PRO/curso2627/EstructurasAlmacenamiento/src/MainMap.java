import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class MainMap {

    public static void main(String[] args) {
        HashMap<String, String> nombres = new HashMap<>();
        nombres.put("1234A","Borja");
        nombres.put("1234B","Laura");
        nombres.put("1234C","Juan");
        System.out.println("Tamaño "+nombres.size());
        nombres.remove("1234C");
        System.out.println(nombres.get("1234C"));

        Iterator<String> iterator = nombres.values().iterator();
        for (Iterator<String> it = iterator; it.hasNext(); ) {
            String item = it.next();
            System.out.println(item);
        }

        Set<String> keys = nombres.keySet();
        for (String item: keys) {
            System.out.println(item);
            System.out.println(nombres.get(item));
        }
    }
}
