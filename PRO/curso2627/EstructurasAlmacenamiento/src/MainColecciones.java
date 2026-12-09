import java.util.ArrayList;
import java.util.function.Predicate;

public class MainColecciones {

    public static void main(String[] args) {
        ArrayList<String> nombre = new ArrayList<>();

        System.out.println("Tamaño "+nombre.size());
        nombre.add("Borja");
        nombre.add("Juan");
        nombre.add("Laura");
        // nombre.remove("Laura");
        nombre.removeIf(new Predicate<String>() {
            @Override
            public boolean test(String string) {
                return string.length() != 5;
            }
        });
        System.out.println("Nuevo tamaño "+nombre.size());
        System.out.println(nombre.get(0));
        System.out.println(nombre.get(1));

        for (String item: nombre) {
            System.out.println(item);
        }

        for (String item: nombre) {
            System.out.println(item);
        }

    }
}
