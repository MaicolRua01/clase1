package ejercicio2.clases;

public class AbogadoCivil extends Abogado {

    public AbogadoCivil(String nombre, String identificacion) {
        super(nombre, identificacion);
    }

    @Override
    public void defenderCaso() {
        System.out.println("Especialidad civil: Resolviendo un conflicto por un contrato de arrendamiento.");
    }

}