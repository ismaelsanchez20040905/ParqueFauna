package org.example.animales;

import org.example.contratos.Buceador;
import org.example.contratos.Nadador;
import org.example.modelo.Animal;
import org.example.modelo.Pez;

public class Tiburon extends Pez implements Nadador, Buceador {
    public Tiburon(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoAgua) {
        super(id, nombre, edad, peso, energia, habitad, tipoAgua);
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)){
            System.out.println(getNombre()+ " esta buceando ");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre()+ " esta nadando ");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() + " dice: (los peces no tienen sonido real)");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Tiburon";
    }

    @Override
    public Tiburon copia() {
        Tiburon t= new Tiburon(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getTipoAgua());
        t.setCantidadAlientos(getCantidadAlientos());
        return t;

    }
}
