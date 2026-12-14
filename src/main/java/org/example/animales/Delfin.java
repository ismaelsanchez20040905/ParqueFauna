package org.example.animales;

import org.example.contratos.Buceador;
import org.example.contratos.Nadador;
import org.example.modelo.Animal;
import org.example.modelo.Mamifero;

public class Delfin extends Mamifero implements Nadador, Buceador{

    public Delfin(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad, tipoPelaje);
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)){
            System.out.println(getNombre() +" esta boceando");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre() +" esta nadando");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice: ¡Iiiik iiiik!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Delfin";
    }

    @Override
    public Delfin copia() {
        Delfin d= new Delfin(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getTipoPelaje());
        d.setCantidadAlientos(getCantidadAlientos());
        return d;
    }
}
