package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Nadador;
import org.example.contratos.Trepador;
import org.example.modelo.Animal;
import org.example.modelo.Reptil;

public class Iguana extends Reptil implements Caminante, Nadador, Trepador {

    public Iguana(int id, String nombre, int edad, double peso, int energia, String habitad, double temperaturaCorporal) {
        super(id, nombre, edad, peso, energia, habitad, temperaturaCorporal);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre()+ " esta nadando");
        }
    }

    @Override
    public void trepar() {
        if (consumirEnergia(12)){
            System.out.println(getNombre()+ " esta trepando");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice: ¡Tsss!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Iguana";
    }

    @Override
    public Iguana copia() {
        Iguana i= new Iguana(getId(), getNombre(), getEdad(),getPeso(), getEnergia(), getHabitad(), getTemperaturaCorporal());
        i.setCantidadAlientos(getCantidadAlientos());
        return i;
    }
}
