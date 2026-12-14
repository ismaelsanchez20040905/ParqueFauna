package org.example.animales;

import org.example.contratos.Buceador;
import org.example.contratos.Caminante;
import org.example.contratos.Nadador;
import org.example.modelo.Animal;
import org.example.modelo.Mamifero;

public class Nutria extends Mamifero implements Nadador, Buceador, Caminante {

    public Nutria(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad, tipoPelaje);
    }

    @Override
    public void bucear() {
        if (consumirEnergia(18)){
            System.out.println(getNombre()+ " esta buceando ");
        }
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ " esta caminando ");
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
        System.out.println(getNombre()+ " dice: ¡Eek eek!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Nutria";
    }

    @Override
    public Nutria copia() {
        Nutria n= new Nutria(getId(), getNombre(), getEdad(),getPeso(), getEnergia(), getHabitad(), getTipoPelaje());
        n.setCantidadAlientos(getCantidadAlientos());
        return n;
    }
}
