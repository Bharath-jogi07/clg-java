package module4;
import java.util.ArrayList;

public class ListExample {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("Arjun");
        list.add("Rahul");
        list.add("Fatima");
        list.add("Mohan");
        list.add("Sana");

        list.remove("Mohan");

        System.out.println(list);
    }
}
