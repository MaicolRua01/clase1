package ejercicio2.clases;

public class AbogadoPenal extends Abogado {

    public AbogadoPenal(String nombre, String identificacion) {
        super(nombre, identificacion);
    }

    @Override
    public void defenderCaso() {
        System.out.println("Especialidad penal: Defendiendo al cliente ante el juez en un juicio penal.");
    }

}