package mj6_Colecciones;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Letras {
    public static void main(String[] args) {
        Set<String> letras = new HashSet<>();
        System.out.println(letras.add("A"));
        System.out.println(letras.add("B"));
        System.out.println(letras.add("A"));
        System.out.println("Distintas: " + letras.size() + " " + letras);
        System.out.println();
    }
}