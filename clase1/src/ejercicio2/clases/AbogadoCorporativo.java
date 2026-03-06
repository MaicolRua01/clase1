package ejercicio2.clases;

public class AbogadoCorporativo extends Abogado {

    public AbogadoCorporativo(String nombre, String identificacion) {
        super(nombre, identificacion);
    }

    @Override
    public void defenderCaso() {
        System.out.println("Especialidad corporativa: Asesorando a una empresa en sus procesos legales.");
    }

}