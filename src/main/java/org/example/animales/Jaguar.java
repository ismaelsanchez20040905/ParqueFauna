package org.example.animales;

import org.example.contratos.Caminante;
import org.example.contratos.Corredor;
import org.example.contratos.Nadador;
import org.example.contratos.Trepador;
import org.example.modelo.Animal;
import org.example.modelo.Mamifero;

public class Jaguar extends Mamifero implements Nadador, Caminante, Trepador, Corredor {

    public Jaguar(int id, String nombre, int edad, double peso, int energia, String habitad, String tipoPelaje) {
        super(id, nombre, edad, peso, energia, habitad, tipoPelaje);
    }

    @Override
    public void caminar() {
        if (consumirEnergia(5)){
            System.out.println(getNombre()+ "esta caminando");
        }
    }

    @Override
    public void correr() {
        if (consumirEnergia(20)){
            System.out.println(getNombre()+ "esta corriendo");
        }
    }

    @Override
    public void nadar() {
        if (consumirEnergia(10)){
            System.out.println(getNombre()+ "esta nadando");
        }
    }

    @Override
    public void trepar() {
        if (consumirEnergia(12)){
            System.out.println(getNombre()+ "esta trepando");
        }
    }

    @Override
    public void emitirSonido() {
        System.out.println(getNombre()+ "dice: ¡Grrrr!");
    }

    @Override
    public String obtenerTipoAnimal() {
        return "Jaguar";
    }

    @Override
    public Jaguar copia() {
        Jaguar j= new Jaguar(getId(), getNombre(), getEdad(), getPeso(), getEnergia(), getHabitad(), getTipoPelaje());
        j.setCantidadAlientos(getCantidadAlientos());
        return j;
    }
}
