package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Nadador;
import org.example.contratos.Volador;
import org.example.modelo.Ave;

public class Pelicano extends Ave implements Caminante, Volador, Nadador {
    public Pelicano(int id, String nombre, int edad, double peso, int energia, String habitad, double envergaduraAlas) {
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
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre()+ " esta nadando");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice: ¡Grrr!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Ganso";
    }

    @Override
    public Pelicano copia() {
        Pelicano p = new Pelicano(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getEnvergaduraAlas());
        p.setCantidadAlientos(getCantidadAlientos());
        return  p;

    }
}
