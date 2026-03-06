package ejercicio1.clases;

import ejercicio1.interfaces.Abogado;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        List<Abogado> listaAbogados = new ArrayList<>();
        listaAbogados.add(new AbogadoPenal());
        listaAbogados.add(new AbogadoCivil());
        listaAbogados.add(new AbogadoCorporativo());

        System.out.println("--- Reporte de actividades de la lista de abogados donchi ---\n");

        for (Abogado abogado : listaAbogados) {
            abogado.defenderCaso();
        }

        System.out.println("\n-----------------------------------------------------");
    }
}