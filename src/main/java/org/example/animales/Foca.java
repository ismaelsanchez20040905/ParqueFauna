package org.example.animales;

import org.example.contratos.Buceador;
import org.example.contratos.Caminante;
import org.example.contratos.Nadador;
import org.example.modelo.Animal;
import org.example.modelo.Mamifero;

public class Foca extends Mamifero implements Nadador, Caminante, Buceador {

    public Foca(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad, tipoPelaje);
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
        System.out.println(getNombre() +" dice ¡Ar ar ar!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Foca";
    }

    @Override
    public Foca copia() {
        Foca f= new Foca(getId(), getNombre(), getEdad(), getPeso(),getEnergia(),getHabitad(), getTipoPelaje());
        f.setCantidadAlientos(getCantidadAlientos());
        return f;
    }
}
