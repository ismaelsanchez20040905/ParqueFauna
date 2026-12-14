package org.example.animales;

import org.example.contratos.Buceador;
import org.example.contratos.Caminante;
import org.example.contratos.Nadador;
import org.example.modelo.Animal;
import org.example.modelo.Ave;

public class Pinguino extends Ave implements Nadador, Caminante, Buceador {

    public Pinguino(int id, String nombre, int edad, double peso, int energia, String habitad, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitad, envergaduraAlas);
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)){
            System.out.println(getNombre()+ " esta buceando");
        }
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
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice: ¡Ronk ronk ");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pinguino";
    }

    @Override
    public Pinguino copia() {
        Pinguino p = new Pinguino(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getEnvergaduraAlas());
        p.setCantidadAlientos(getCantidadAlientos());
        return  p;

    }
}
