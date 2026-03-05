package Cwiczenie;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Integer> liczby = new ArrayList<>();
        liczby.add(10);
        liczby.add(20);
        liczby.add(0, 5);
        liczby.remove(1);
        // powinno wyswietlic 5 i 20

        System.out.println(liczby);

        //wyswietla 5 i 20
    }
}