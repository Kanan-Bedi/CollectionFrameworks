import java.util.HashMap;

//Key value pairs
//No order
//Null Key allowed (only one)

public class HashMapDemo {
    public static void main(String[] args){
        HashMap<Integer, String> map = new HashMap<>();
        map.put(101, "Kanan");
        map.put(102, "Arpita");
        map.put(103, "Mrunali");
        map.put(104, "Priyal");

        System.out.println(map.get(102));

    }
}
