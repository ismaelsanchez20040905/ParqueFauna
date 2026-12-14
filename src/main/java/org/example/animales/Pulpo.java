package org.example.animales;

import org.example.contratos.Buceador;
import org.example.contratos.Nadador;
import org.example.modelo.Animal;
import org.example.modelo.Invertebrados;

public class Pulpo extends Invertebrados implements Nadador, Buceador {

    public Pulpo(int id, String nombre, int edad, double peso, int energia, String habitad, String terreMarin) {
        super(id, nombre, edad, peso, energia, habitad, terreMarin);
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)){
            System.out.println(getNombre()+ " esta buceando");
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
        System.out.println(getNombre() +"dice:(los peces no tienen sonido real)");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Pulpo";
    }

    @Override
    public Pulpo copia() {
        Pulpo p= new Pulpo(getId(), getNombre(),getEdad(), getPeso(),getEnergia(), getHabitad(), getTerreMarin());
        p.setCantidadAlientos(getCantidadAlientos());
        return p;
    }
}
