package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Nadador;
import org.example.modelo.Animal;
import org.example.modelo.Reptil;

public class Cocodrilo extends Reptil implements Nadador, Caminante {

    public Cocodrilo(int id, String nombre, int edad, double peso, int energia, String habitad, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitad, temperaturaCorporal);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getEdad()+ " esta caminando");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getEdad()+ " esta nadando");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getEdad()+ " dice: ¡Grrrawr!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Cocodrilo";
    }

    @Override
    public Cocodrilo copia() {
        Cocodrilo c= new Cocodrilo(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getTemperaturaCorporal());
        c.setCantidadAlientos(getCantidadAlientos());
        return c;
    }
}
