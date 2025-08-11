import java.util.HashSet;

//No duplicates, Unordered, Backed by Hashing, (Use Case: unique id, username)

public class HashSetDemo {
    public static void main(String[] args){
        HashSet<String> countries = new HashSet<>();
        countries.add("India");
        countries.add("USA");
        countries.add("India"); //ignores dupes

        System.out.println(countries);
    }
}
