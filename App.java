import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class App {
    public static void main(String[] args) throws Exception {

        Map<Integer, String> map = new TreeMap<>();

        map.put(1, "Mouse");
          map.put(2, "Teclado");
            map.put(3, "Botoncito");
              map.put(1, "Mouse Gamer");
              map.put(10, "test");

              System.out.println(map);
              String value = map.get(0);
              System.out.println(value);

              boolean exsit = map.containsKey(5);
              System.out.println("existe la key 10?"+ exsit);

              for(Map.Entry<Integer, String> entry : map.entrySet()){
              System.out.println("la key es: " + entry.getKey() + "el valor es:"+entry.getValue());
              }
              int size=map.size();
              System.out.println("el tamaño es de: " + size);
    }
}
