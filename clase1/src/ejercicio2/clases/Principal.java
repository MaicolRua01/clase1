package ejercicio2.clases;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        List<Abogado> listaDeAbogados = new ArrayList<>();

        listaDeAbogados.add(new AbogadoPenal("Carlos Ramirez", "10203040"));
        listaDeAbogados.add(new AbogadoCivil("Maria Gomez", "10908070"));
        listaDeAbogados.add(new AbogadoCorporativo("Luis Aristizabal", "10506070"));

        System.out.println("--- Lista de profesionales ---");

        for (Abogado abogado : listaDeAbogados) {
            abogado.mostrarDatos();
            abogado.defenderCaso();
            System.out.println("------------------------------");
        }
    }
}