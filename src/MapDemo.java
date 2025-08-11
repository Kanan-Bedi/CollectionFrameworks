import java.util.HashMap;
import java.util.Map;
import java.util.Set;


public class MapDemo {


    public static void main(String[] args) {
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Kanan", 1);
        scores.put("Aripta", 2);


        System.out.println("scores: "+ scores);

        Map<Integer, String> car = new HashMap<>();
        car.put(1, "Enova");
        car.put(2, "Creta");
        System.out.println(car);

        Set<String> keySet = scores.keySet();
        System.out.println(keySet);
        System.out.println();

        Map<String, String> employee = new HashMap<>();
        Employee emp1 = new Employee("HDFC001","Kanan");
        Employee emp2 = new Employee("HDFC002","Arpita");
        //employee.put("HDFC003", new Employee("HDFC003", "Mrunali"));



        employee.put(emp1.EmpId, emp1.name);
        employee.put(emp2.EmpId, emp2.name);

        System.out.println(employee);





    }
}
