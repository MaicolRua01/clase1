package ejercicio1.clases;

import ejercicio1.interfaces.Abogado;

public class AbogadoPenal implements Abogado {

    @Override
    public void defenderCaso() {
        System.out.println("Abogado penal: Presentando pruebas y argumentos para defender la libertad del cliente ante el juez penal.");
    }

}