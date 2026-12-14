package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Trepador;
import org.example.modelo.Animal;
import org.example.modelo.Mamifero;

public class Koala extends Mamifero implements Caminante, Trepador {
    public Koala(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad, tipoPelaje);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre() + " esta caminando");
        }
    }

    @Override
    public void trepar() {
        if (consumirEnergia(12)){
            System.out.println(getNombre() + " esta trepando");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ " dice: ¡Grunt!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Koala";
    }

    @Override
    public Koala copia() {
        Koala k= new Koala(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getTipoPelaje());
        k.setCantidadAlientos(getCantidadAlientos());
        return k;
    }
}
