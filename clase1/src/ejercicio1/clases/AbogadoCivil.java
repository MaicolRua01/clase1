package ejercicio1.clases;

import ejercicio1.interfaces.Abogado;

public class AbogadoCivil implements Abogado {

    @Override
    public void defenderCaso() {
        System.out.println("Abogado civil: Mediando en una disputa por incumplimiento de contratos y protegiendo el patrimonio del cliente.");
    }

}