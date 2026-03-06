package ejercicio1.clases;

import ejercicio1.interfaces.Abogado;

public class AbogadoCorporativo implements Abogado {

    @Override
    public void defenderCaso() {
        System.out.println("Abogado corporativo: Asesorando a la junta directiva en el marco legal para la fusión y adquisición de empresas.");
    }

}