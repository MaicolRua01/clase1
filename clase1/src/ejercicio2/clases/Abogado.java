package ejercicio2.clases;

abstract class Abogado {

    protected String nombre;
    protected String identificacion;

    public Abogado(String nombre, String identificacion) {
        this.nombre = nombre;
        this.identificacion = identificacion;
    }

    public abstract void defenderCaso();

    public void mostrarDatos() {
        System.out.println("Nombre: " + this.nombre + " | ID: " + this.identificacion);
    }

}