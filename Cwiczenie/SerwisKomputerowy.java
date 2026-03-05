package Cwiczenie;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class SerwisKomputerowy {
    public static void main(String[] args) {


        List<String> kolejkaNapraw = new ArrayList<>();


        Stack<String> historiaNapraw = new Stack<>();


        kolejkaNapraw.add("Laptop Dell");
        kolejkaNapraw.add("Telefon iPhone");
        kolejkaNapraw.add("Monitor LG");
        kolejkaNapraw.add("Konsola PS5");

        System.out.println("Urządzenia w kolejce do naprawy:");
        System.out.println(kolejkaNapraw);


        String naprawioneUrzadzenie = kolejkaNapraw.remove(0);
        historiaNapraw.push(naprawioneUrzadzenie);

        System.out.println("\nNaprawiono urządzenie: " + naprawioneUrzadzenie);


        System.out.println("\nPozostałe urządzenia do naprawy:");
        System.out.println(kolejkaNapraw);


        System.out.println("\nOstatnio naprawione urządzenie:");
        System.out.println(historiaNapraw.peek());
    }
}