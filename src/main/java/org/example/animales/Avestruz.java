package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Corredor;
import org.example.modelo.Ave;

public class Avestruz extends Ave implements Corredor, Caminante {

    public Avestruz(int id, String nombre, int edad, double peso, int energia, String habitad, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitad, envergaduraAlas);
    }



    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
        }
    }

    @Override
    public void correr() {
        if (consumirEnergia(20)){
            System.out.println(getNombre()+ " esta corriendo");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice: ¡Bum bum!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Avestruz";
    }

    @Override
    public Avestruz copia() {
        Avestruz a = new Avestruz(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getEnvergaduraAlas());
        a.setCantidadAlientos(getCantidadAlientos());
        return  a;

    }
}
