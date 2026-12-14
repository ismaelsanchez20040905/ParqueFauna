package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Trepador;
import org.example.contratos.Volador;
import org.example.modelo.Ave;

public class Loro extends Ave implements Caminante, Volador, Trepador {
    public Loro(int id, String nombre, int edad, double peso, int energia, String habitad, double envergaduraAlas) {
        super(id, nombre, edad, peso, energia, habitad, envergaduraAlas);
    }

    @Override
    public void volar() {
        if (consumirEnergia(15)){
            System.out.println(getNombre()+ " esta volando");
        }
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando");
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
        System.out.println(getNombre()+ " dice: ¡Hola, hola!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Loro";
    }

    @Override
    public Loro copia() {
        Loro l = new Loro(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getEnvergaduraAlas());
        l.setCantidadAlientos(getCantidadAlientos());
        return  l;

    }

}
