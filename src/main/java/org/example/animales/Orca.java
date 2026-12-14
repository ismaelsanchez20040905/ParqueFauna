package org.example.animales;

import org.example.contratos.Buceador;
import org.example.contratos.Nadador;
import org.example.modelo.Animal;
import org.example.modelo.Mamifero;

public class Orca extends Mamifero implements Nadador, Buceador {

    public Orca(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad, tipoPelaje);
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)){
            System.out.println(getNombre()+ " esta bucenado");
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
        System.out.println(getNombre()+ " dice: ¡Eeeee!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Orca";
    }

    @Override
    public Orca copia() {
        Orca o= new Orca(getId(), getNombre(), getEdad(),getPeso(), getEnergia(),getHabitad(), getTipoPelaje());
        o.setCantidadAlientos(getCantidadAlientos());
        return o;
    }
}
