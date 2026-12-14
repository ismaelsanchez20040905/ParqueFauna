package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Trepador;
import org.example.modelo.Animal;
import org.example.modelo.Mamifero;

public class Mono extends Mamifero implements Caminante, Trepador {

    public Mono(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad, tipoPelaje);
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
        System.out.println(getNombre()+ "dice: ¡Uh uh ah ah!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Mono";
    }

    @Override
    public Mono copia() {
        Mono m= new Mono(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getTipoPelaje());
        m.setCantidadAlientos(getCantidadAlientos());
        return m;
    }
}
