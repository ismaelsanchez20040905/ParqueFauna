package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Corredor;
import org.example.contratos.Nadador;
import org.example.contratos.Trepador;
import org.example.modelo.Animal;
import org.example.modelo.Mamifero;

public class Oso extends Mamifero implements Caminante, Nadador, Trepador, Corredor {
    public Oso(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad, tipoPelaje);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getEdad()+ " esta caminando");
        }
    }

    @Override
    public void correr() {
        if (consumirEnergia(20)){
            System.out.println(getEdad()+ " esta corriendo");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getEdad()+ " esta nadando");
        }
    }

    @Override
    public void trepar() {
        if (consumirEnergia(12)){
            System.out.println(getEdad()+ " esta trepando");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre() +" ¡Grrraaar!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Oso";
    }

    @Override
    public Oso copia() {
        Oso o= new Oso(getId(),getNombre(), getEdad(), getPeso(),getEnergia(), getHabitad(), getTipoPelaje());
        o.setCantidadAlientos(getCantidadAlientos());
        return o;
    }
}
